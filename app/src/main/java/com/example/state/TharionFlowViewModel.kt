package com.example.state

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class TharionUiState(
    val destination: AppDestination = AppDestination.Splash,
    val authStep: AuthStep = AuthStep.IDENTITY,
    val isStepNavigatingForward: Boolean = true,
    val form: AuthFormState = AuthFormState(),
    val errors: AuthFieldErrors = AuthFieldErrors(),
    val hasCompletedSplash: Boolean = false,
)

/**
 * Shared Phase 1 flow state holder.
 * Holds form state strictly in memory — never writes credentials or personal
 * details to disk, logs, or external services.
 */
class TharionFlowViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TharionUiState())
    val uiState: StateFlow<TharionUiState> = _uiState.asStateFlow()

    /**
     * Guarded completion callback so splash transitions cannot trigger more than once.
     */
    fun onSplashAnimationComplete() {
        _uiState.update { state ->
            if (state.hasCompletedSplash || state.destination != AppDestination.Splash) {
                state
            } else {
                state.copy(
                    destination = AppDestination.Auth,
                    hasCompletedSplash = true,
                )
            }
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
            )
        }
    }

    fun onPasswordChanged(value: String) {
        _uiState.update { state ->
            state.copy(
                form = state.form.copy(password = value),
                errors = state.errors.copy(
                    password = if (state.errors.password != null) {
                        AuthValidator.validatePassword(value)
                    } else {
                        null
                    },
                ),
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
                )
            }
        }
    }

    /**
     * Navigates back to Step 1 while preserving all entered form values.
     */
    fun onBackToIdentity() {
        _uiState.update { state ->
            if (state.authStep == AuthStep.IDENTITY) {
                state
            } else {
                state.copy(
                    authStep = AuthStep.IDENTITY,
                    isStepNavigatingForward = false,
                    errors = state.errors.copy(password = null),
                )
            }
        }
    }

    /**
     * Validates Step 2 and clears the sensitive in-memory password right before
     * entering the initial blank application screen.
     */
    fun onSubmitPassword() {
        _uiState.update { state ->
            val passwordError = AuthValidator.validatePassword(state.form.password)
            if (passwordError != null) {
                state.copy(errors = state.errors.copy(password = passwordError))
            } else {
                state.copy(
                    destination = AppDestination.InitialBlack,
                    form = AuthFormState(),
                    errors = AuthFieldErrors(),
                )
            }
        }
    }
}
