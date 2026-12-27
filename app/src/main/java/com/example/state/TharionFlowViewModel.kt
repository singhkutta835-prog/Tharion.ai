package com.example.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.auth.AuthError
import com.example.auth.AuthRepository
import com.example.auth.AuthResult
import com.example.auth.AuthUser
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Feedback message displayed cleanly inside auth and email-verification views.
 */
sealed interface AuthBannerMessage {
    data class Error(val error: AuthError) : AuthBannerMessage
    data object VerificationEmailSent : AuthBannerMessage
    data object VerificationNotConfirmedYet : AuthBannerMessage
    data object PasswordResetEmailSent : AuthBannerMessage
    data object LocalDevAuthUnavailable : AuthBannerMessage
}

data class TharionUiState(
    val destination: AppDestination = AppDestination.Splash,
    val authMode: AuthMode = AuthMode.REGISTER,
    val authStep: AuthStep = AuthStep.IDENTITY,
    val isStepNavigatingForward: Boolean = true,
    val form: AuthFormState = AuthFormState(),
    val errors: AuthFieldErrors = AuthFieldErrors(),
    val hasCompletedSplash: Boolean = false,
    val isLoading: Boolean = false,
    val banner: AuthBannerMessage? = null,
    val currentUser: AuthUser? = null,
    val resendCooldownSeconds: Int = 0,
    val isSessionCheckComplete: Boolean = false,
)

/**
 * Central state holder for splash orchestration, onboarding/registration,
 * email verification enforcement (when a cloud provider is active), login,
 * password reset, session restoration, and sign-out.
 *
 * Security invariants:
 * - When a cloud auth provider is attached (`isLocalDevMode == false`), never
 *   grants [AppDestination.InitialBlack] unless reload confirms `isEmailVerified == true`.
 * - In temporary local development mode (`isLocalDevMode == true`), validates
 *   inputs locally, discards passwords immediately, never claims an account or
 *   email verification occurred, and allows direct frontend access.
 * - Never stores passwords in local storage or logs.
 * - Guards async auth mutations with [TharionUiState.isLoading] to prevent duplicate requests.
 */
class TharionFlowViewModel(
    private val authRepository: AuthRepository,
    private val resendCooldownDurationSeconds: Int = DEFAULT_RESEND_COOLDOWN_SECONDS,
) : ViewModel() {

    private val _uiState = MutableStateFlow(TharionUiState())
    val uiState: StateFlow<TharionUiState> = _uiState.asStateFlow()

    private var cooldownJob: Job? = null
    private var pendingSplashRoute: AppDestination? = null

    init {
        restoreSession()
    }

    /**
     * Checks whether a session exists on launch. In local dev mode this only
     * reflects an in-memory session; with a cloud provider it reloads the
     * account before granting access to any protected screen.
     */
    private fun restoreSession() {
        val existingUser = authRepository.getCurrentUser()
        if (existingUser == null) {
            completeSessionCheck(target = AppDestination.Auth, user = null, banner = null)
            return
        }

        if (authRepository.isLocalDevMode) {
            completeSessionCheck(
                target = AppDestination.InitialBlack,
                user = existingUser,
                banner = null,
            )
            return
        }

        viewModelScope.launch {
            when (val reloaded = authRepository.reloadCurrentUser()) {
                is AuthResult.Success -> {
                    val user = reloaded.data
                    when {
                        user == null -> {
                            completeSessionCheck(
                                target = AppDestination.Auth,
                                user = null,
                                banner = null,
                            )
                        }
                        user.isEmailVerified -> {
                            completeSessionCheck(
                                target = AppDestination.InitialBlack,
                                user = user,
                                banner = null,
                            )
                        }
                        else -> {
                            completeSessionCheck(
                                target = AppDestination.VerifyEmail,
                                user = user,
                                banner = null,
                            )
                        }
                    }
                }
                is AuthResult.Failure -> {
                    if (reloaded.error == AuthError.SessionExpired) {
                        completeSessionCheck(
                            target = AppDestination.Auth,
                            user = null,
                            banner = null,
                        )
                    } else {
                        // Never bypass verification when reload fails (e.g., offline startup).
                        completeSessionCheck(
                            target = AppDestination.VerifyEmail,
                            user = existingUser.copy(isEmailVerified = false),
                            banner = AuthBannerMessage.Error(reloaded.error),
                        )
                    }
                }
            }
        }
    }

    private fun completeSessionCheck(
        target: AppDestination,
        user: AuthUser?,
        banner: AuthBannerMessage?,
    ) {
        _uiState.update { state ->
            val nextDestination = if (state.hasCompletedSplash && state.destination == AppDestination.Splash) {
                target
            } else {
                pendingSplashRoute = target
                state.destination
            }
            state.copy(
                destination = nextDestination,
                currentUser = user,
                banner = banner,
                isSessionCheckComplete = true,
            )
        }
    }

    /**
     * Guarded completion callback so splash transitions cannot trigger more than once.
     */
    fun onSplashAnimationComplete() {
        _uiState.update { state ->
            if (state.hasCompletedSplash || state.destination != AppDestination.Splash) {
                state
            } else if (state.isSessionCheckComplete) {
                val resolvedTarget = pendingSplashRoute ?: AppDestination.Auth
                pendingSplashRoute = null
                state.copy(
                    destination = resolvedTarget,
                    hasCompletedSplash = true,
                )
            } else {
                // Splash finished while session reload is still in flight; completeSessionCheck will route.
                state.copy(hasCompletedSplash = true)
            }
        }
    }

    fun onSwitchAuthMode(mode: AuthMode) {
        _uiState.update { state ->
            if (state.isLoading || state.authMode == mode) return@update state
            state.copy(
                authMode = mode,
                authStep = if (mode == AuthMode.REGISTER) AuthStep.IDENTITY else state.authStep,
                form = state.form.copy(password = "", isPasswordVisible = false),
                errors = AuthFieldErrors(),
                banner = null,
            )
        }
    }

    fun onFullNameChanged(value: String) {
        _uiState.update { state ->
            state.copy(
                form = state.form.copy(fullName = value),
                errors = state.errors.copy(
                    fullName = if (state.errors.fullName != null) {
                        AuthValidator.validateFullName(value)
                    } else {
                        null
                    },
                ),
                banner = null,
            )
        }
    }

    fun onMobileNumberChanged(value: String) {
        _uiState.update { state ->
            state.copy(
                form = state.form.copy(mobileNumber = value),
                errors = state.errors.copy(
                    mobileNumber = if (state.errors.mobileNumber != null) {
                        AuthValidator.validateMobile(value)
                    } else {
                        null
                    },
                ),
                banner = null,
            )
        }
    }

    fun onEmailChanged(value: String) {
        _uiState.update { state ->
            state.copy(
                form = state.form.copy(email = value),
                errors = state.errors.copy(
                    email = if (state.errors.email != null) {
                        AuthValidator.validateEmail(value)
                    } else {
                        null
                    },
                ),
                banner = null,
            )
        }
    }

    fun onPasswordChanged(value: String) {
        _uiState.update { state ->
            val updatedError = if (state.errors.password != null) {
                if (state.authMode == AuthMode.LOGIN) {
                    AuthValidator.validateLoginPassword(value)
                } else {
                    AuthValidator.validatePassword(value)
                }
            } else {
                null
            }
            state.copy(
                form = state.form.copy(password = value),
                errors = state.errors.copy(password = updatedError),
                banner = null,
            )
        }
    }

    fun onTogglePasswordVisibility() {
        _uiState.update { state ->
            state.copy(
                form = state.form.copy(isPasswordVisible = !state.form.isPasswordVisible),
            )
        }
    }

    fun onContinueFromIdentity() {
        _uiState.update { state ->
            val validation = AuthValidator.validateIdentityStep(state.form)
            if (validation.hasIdentityErrors) {
                state.copy(
                    errors = state.errors.copy(
                        fullName = validation.fullName,
                        mobileNumber = validation.mobileNumber,
                        email = validation.email,
                    ),
                    banner = null,
                )
            } else {
                state.copy(
                    authStep = AuthStep.PASSWORD,
                    isStepNavigatingForward = true,
                    errors = state.errors.copy(
                        fullName = null,
                        mobileNumber = null,
                        email = null,
                    ),
                    banner = null,
                )
            }
        }
    }

    /**
     * Navigates back to Step 1 while preserving all entered form values.
     */
    fun onBackToIdentity() {
        _uiState.update { state ->
            if (state.isLoading || state.authStep == AuthStep.IDENTITY) {
                state
            } else {
                state.copy(
                    authStep = AuthStep.IDENTITY,
                    isStepNavigatingForward = false,
                    errors = state.errors.copy(password = null),
                    banner = null,
                )
            }
        }
    }

    /**
     * Submits the registration form. With a cloud provider, creates an account
     * and requires email verification. In local development mode, validates
     * inputs, discards the password, and enters the frontend without claiming
     * an account was created or verified.
     */
    fun onSubmitRegistration() {
        val snapshot = _uiState.value
        if (snapshot.isLoading) return

        val identityErrors = AuthValidator.validateIdentityStep(snapshot.form)
        if (identityErrors.hasIdentityErrors) {
            _uiState.update {
                it.copy(
                    authStep = AuthStep.IDENTITY,
                    isStepNavigatingForward = false,
                    errors = identityErrors,
                )
            }
            return
        }

        val passwordError = AuthValidator.validatePassword(snapshot.form.password)
        if (passwordError != null) {
            _uiState.update { it.copy(errors = it.errors.copy(password = passwordError)) }
            return
        }

        _uiState.update { it.copy(isLoading = true, banner = null) }

        val fullName = snapshot.form.fullName.trim()
        val email = snapshot.form.email.trim()
        val password = snapshot.form.password

        viewModelScope.launch {
            when (val result = authRepository.registerWithEmail(fullName, email, password)) {
                is AuthResult.Success -> {
                    val outcome = result.data
                    if (authRepository.isLocalDevMode) {
                        _uiState.update {
                            it.copy(
                                destination = AppDestination.InitialBlack,
                                currentUser = outcome.user,
                                form = AuthFormState(),
                                errors = AuthFieldErrors(),
                                isLoading = false,
                                banner = null,
                            )
                        }
                    } else {
                        val banner = if (outcome.verificationEmailSent) {
                            AuthBannerMessage.VerificationEmailSent
                        } else {
                            AuthBannerMessage.Error(outcome.verificationError ?: AuthError.Unknown())
                        }
                        _uiState.update {
                            it.copy(
                                destination = AppDestination.VerifyEmail,
                                currentUser = outcome.user,
                                form = AuthFormState(),
                                errors = AuthFieldErrors(),
                                isLoading = false,
                                banner = banner,
                            )
                        }
                        if (outcome.verificationEmailSent) {
                            startResendCooldown()
                        }
                    }
                }
                is AuthResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            banner = AuthBannerMessage.Error(result.error),
                        )
                    }
                }
            }
        }
    }

    /**
     * Submits login credentials. With a cloud provider, authenticates and
     * checks verified-email status. In local development mode, validates inputs
     * locally and proceeds directly into the frontend experience.
     */
    fun onSubmitLogin() {
        val snapshot = _uiState.value
        if (snapshot.isLoading) return

        val validation = AuthValidator.validateLoginForm(snapshot.form)
        if (validation.email != null || validation.password != null) {
            _uiState.update { it.copy(errors = validation, banner = null) }
            return
        }

        _uiState.update { it.copy(isLoading = true, banner = null) }

        val email = snapshot.form.email.trim()
        val password = snapshot.form.password

        viewModelScope.launch {
            when (val result = authRepository.signInWithEmail(email, password)) {
                is AuthResult.Success -> {
                    val user = result.data
                    if (authRepository.isLocalDevMode || user.isEmailVerified) {
                        _uiState.update {
                            it.copy(
                                destination = AppDestination.InitialBlack,
                                currentUser = user,
                                form = AuthFormState(),
                                errors = AuthFieldErrors(),
                                isLoading = false,
                                banner = null,
                            )
                        }
                    } else {
                        _uiState.update {
                            it.copy(
                                destination = AppDestination.VerifyEmail,
                                currentUser = user,
                                form = AuthFormState(),
                                errors = AuthFieldErrors(),
                                isLoading = false,
                                banner = AuthBannerMessage.VerificationNotConfirmedYet,
                            )
                        }
                    }
                }
                is AuthResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            banner = AuthBannerMessage.Error(result.error),
                        )
                    }
                }
            }
        }
    }

    /**
     * Dispatches a password-reset email when a cloud provider is active, or
     * shows an honest unavailable notice in local development mode.
     */
    fun onSubmitPasswordReset() {
        val snapshot = _uiState.value
        if (snapshot.isLoading) return

        val emailError = AuthValidator.validateEmail(snapshot.form.email)
        if (emailError != null) {
            _uiState.update { it.copy(errors = it.errors.copy(email = emailError), banner = null) }
            return
        }

        if (authRepository.isLocalDevMode) {
            _uiState.update {
                it.copy(
                    isLoading = false,
                    banner = AuthBannerMessage.LocalDevAuthUnavailable,
                )
            }
            return
        }

        _uiState.update { it.copy(isLoading = true, banner = null) }
        val email = snapshot.form.email.trim()

        viewModelScope.launch {
            when (val result = authRepository.sendPasswordResetEmail(email)) {
                is AuthResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            banner = AuthBannerMessage.PasswordResetEmailSent,
                        )
                    }
                }
                is AuthResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            banner = AuthBannerMessage.Error(result.error),
                        )
                    }
                }
            }
        }
    }

    /**
     * Reloads the current user from the active auth provider and unlocks
     * [AppDestination.InitialBlack] strictly when `isEmailVerified == true`.
     */
    fun onRefreshVerificationStatus(silentIfUnverified: Boolean = false) {
        val snapshot = _uiState.value
        if (snapshot.isLoading || snapshot.destination != AppDestination.VerifyEmail) return

        _uiState.update {
            it.copy(
                isLoading = !silentIfUnverified,
                banner = if (silentIfUnverified) it.banner else null,
            )
        }

        viewModelScope.launch {
            when (val result = authRepository.reloadCurrentUser()) {
                is AuthResult.Success -> {
                    val user = result.data
                    when {
                        user == null -> {
                            cooldownJob?.cancel()
                            _uiState.update {
                                it.copy(
                                    destination = AppDestination.Auth,
                                    authMode = AuthMode.LOGIN,
                                    currentUser = null,
                                    isLoading = false,
                                    resendCooldownSeconds = 0,
                                    banner = AuthBannerMessage.Error(AuthError.SessionExpired),
                                )
                            }
                        }
                        user.isEmailVerified -> {
                            cooldownJob?.cancel()
                            _uiState.update {
                                it.copy(
                                    destination = AppDestination.InitialBlack,
                                    currentUser = user,
                                    isLoading = false,
                                    resendCooldownSeconds = 0,
                                    banner = null,
                                )
                            }
                        }
                        else -> {
                            _uiState.update {
                                it.copy(
                                    currentUser = user,
                                    isLoading = false,
                                    banner = if (silentIfUnverified) {
                                        it.banner
                                    } else {
                                        AuthBannerMessage.VerificationNotConfirmedYet
                                    },
                                )
                            }
                        }
                    }
                }
                is AuthResult.Failure -> {
                    if (result.error == AuthError.SessionExpired) {
                        cooldownJob?.cancel()
                        _uiState.update {
                            it.copy(
                                destination = AppDestination.Auth,
                                authMode = AuthMode.LOGIN,
                                currentUser = null,
                                isLoading = false,
                                resendCooldownSeconds = 0,
                                banner = AuthBannerMessage.Error(AuthError.SessionExpired),
                            )
                        }
                    } else {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                banner = if (silentIfUnverified) {
                                    it.banner
                                } else {
                                    AuthBannerMessage.Error(result.error)
                                },
                            )
                        }
                    }
                }
            }
        }
    }

    /**
     * Resends the email verification message with a cooldown timer.
     */
    fun onResendVerificationEmail() {
        val snapshot = _uiState.value
        if (snapshot.isLoading || snapshot.resendCooldownSeconds > 0) return

        _uiState.update { it.copy(isLoading = true, banner = null) }

        viewModelScope.launch {
            when (val result = authRepository.sendEmailVerification()) {
                is AuthResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            banner = AuthBannerMessage.VerificationEmailSent,
                        )
                    }
                    startResendCooldown()
                }
                is AuthResult.Failure -> {
                    if (result.error == AuthError.SessionExpired) {
                        cooldownJob?.cancel()
                        _uiState.update {
                            it.copy(
                                destination = AppDestination.Auth,
                                authMode = AuthMode.LOGIN,
                                currentUser = null,
                                isLoading = false,
                                resendCooldownSeconds = 0,
                                banner = AuthBannerMessage.Error(AuthError.SessionExpired),
                            )
                        }
                    } else {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                banner = AuthBannerMessage.Error(result.error),
                            )
                        }
                    }
                }
            }
        }
    }

    /**
     * Signs out of the active session, clears all in-memory user/form state,
     * and returns to the Login view.
     */
    fun onSignOut() {
        cooldownJob?.cancel()
        authRepository.signOut()
        _uiState.update {
            TharionUiState(
                destination = AppDestination.Auth,
                authMode = AuthMode.LOGIN,
                authStep = AuthStep.IDENTITY,
                hasCompletedSplash = true,
                isSessionCheckComplete = true,
            )
        }
    }

    private fun startResendCooldown() {
        cooldownJob?.cancel()
        if (resendCooldownDurationSeconds <= 0) return
        cooldownJob = viewModelScope.launch {
            for (remaining in resendCooldownDurationSeconds downTo 1) {
                _uiState.update { it.copy(resendCooldownSeconds = remaining) }
                delay(1_000L)
            }
            _uiState.update { it.copy(resendCooldownSeconds = 0) }
        }
    }

    override fun onCleared() {
        cooldownJob?.cancel()
        super.onCleared()
    }

    companion object {
        const val DEFAULT_RESEND_COOLDOWN_SECONDS = 60

        fun factory(authRepository: AuthRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    require(modelClass.isAssignableFrom(TharionFlowViewModel::class.java)) {
                        "Unsupported ViewModel class: ${modelClass.name}"
                    }
                    return TharionFlowViewModel(authRepository) as T
                }
            }
    }
}
