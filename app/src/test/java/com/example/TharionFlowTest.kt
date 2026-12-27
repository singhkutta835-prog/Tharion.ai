package com.example

import com.example.auth.AuthError
import com.example.auth.AuthRepository
import com.example.auth.AuthResult
import com.example.auth.AuthUser
import com.example.auth.RegistrationOutcome
import com.example.state.AppDestination
import com.example.state.AuthBannerMessage
import com.example.state.AuthMode
import com.example.state.AuthStep
import com.example.state.AuthValidator
import com.example.state.EmailError
import com.example.state.FullNameError
import com.example.state.MobileError
import com.example.state.PasswordError
import com.example.state.TharionFlowViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TharionFlowTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun splashCompletion_isGuardedAgainstDuplicateTriggers() = runTest {
        val repo = FakeAuthRepository()
        val viewModel = TharionFlowViewModel(repo, resendCooldownDurationSeconds = 0)
        assertEquals(AppDestination.Splash, viewModel.uiState.value.destination)

        viewModel.onSplashAnimationComplete()
        assertEquals(AppDestination.Auth, viewModel.uiState.value.destination)
        assertTrue(viewModel.uiState.value.hasCompletedSplash)

        viewModel.onFullNameChanged("Alex Morgan")
        viewModel.onSplashAnimationComplete()
        assertEquals(AppDestination.Auth, viewModel.uiState.value.destination)
        assertEquals("Alex Morgan", viewModel.uiState.value.form.fullName)
    }

    @Test
    fun identityValidation_catchesInvalidInputsAndAllowsValidProgress() = runTest {
        val repo = FakeAuthRepository()
        val viewModel = TharionFlowViewModel(repo, resendCooldownDurationSeconds = 0)
        viewModel.onSplashAnimationComplete()

        viewModel.onContinueFromIdentity()
        assertEquals(AuthStep.IDENTITY, viewModel.uiState.value.authStep)
        assertEquals(FullNameError.REQUIRED, viewModel.uiState.value.errors.fullName)
        assertEquals(MobileError.REQUIRED, viewModel.uiState.value.errors.mobileNumber)
        assertEquals(EmailError.REQUIRED, viewModel.uiState.value.errors.email)

        viewModel.onFullNameChanged("A")
        viewModel.onMobileNumberChanged("123")
        viewModel.onEmailChanged("not-an-email")
        viewModel.onContinueFromIdentity()
        assertEquals(FullNameError.TOO_SHORT, viewModel.uiState.value.errors.fullName)
        assertEquals(MobileError.INVALID_FORMAT, viewModel.uiState.value.errors.mobileNumber)
        assertEquals(EmailError.INVALID_FORMAT, viewModel.uiState.value.errors.email)

        viewModel.onFullNameChanged("Alex Morgan")
        viewModel.onMobileNumberChanged("+1 555 014 8920")
        viewModel.onEmailChanged("alex@tharion.ai")
        viewModel.onContinueFromIdentity()
        assertEquals(AuthStep.PASSWORD, viewModel.uiState.value.authStep)
        assertNull(viewModel.uiState.value.errors.fullName)
        assertNull(viewModel.uiState.value.errors.mobileNumber)
        assertNull(viewModel.uiState.value.errors.email)
    }

    @Test
    fun backNavigation_preservesIdentityFormValues() = runTest {
        val repo = FakeAuthRepository()
        val viewModel = TharionFlowViewModel(repo, resendCooldownDurationSeconds = 0)
        viewModel.onSplashAnimationComplete()
        viewModel.onFullNameChanged("Alex Morgan")
        viewModel.onMobileNumberChanged("+44 20 7946 0958")
        viewModel.onEmailChanged("alex@domain.com")
        viewModel.onContinueFromIdentity()

        viewModel.onPasswordChanged("Secure12")
        viewModel.onBackToIdentity()

        val state = viewModel.uiState.value
        assertEquals(AuthStep.IDENTITY, state.authStep)
        assertEquals("Alex Morgan", state.form.fullName)
        assertEquals("+44 20 7946 0958", state.form.mobileNumber)
        assertEquals("alex@domain.com", state.form.email)
        assertEquals("Secure12", state.form.password)
    }

    @Test
    fun registration_requiresEmailVerificationBeforeGrantingAccess() = runTest {
        val repo = FakeAuthRepository()
        val viewModel = TharionFlowViewModel(repo, resendCooldownDurationSeconds = 0)
        viewModel.onSplashAnimationComplete()
        viewModel.onFullNameChanged("Alex Morgan")
        viewModel.onMobileNumberChanged("+1 555 014 8920")
        viewModel.onEmailChanged("alex@domain.com")
        viewModel.onContinueFromIdentity()

        viewModel.onSubmitRegistration()
        assertEquals(PasswordError.REQUIRED, viewModel.uiState.value.errors.password)

        viewModel.onPasswordChanged("short1")
        viewModel.onSubmitRegistration()
        assertEquals(PasswordError.MIN_LENGTH, viewModel.uiState.value.errors.password)

        viewModel.onPasswordChanged("Tharion2026")
        viewModel.onSubmitRegistration()
        advanceUntilIdle()

        val pendingState = viewModel.uiState.value
        assertEquals(AppDestination.VerifyEmail, pendingState.destination)
        assertEquals(AuthBannerMessage.VerificationEmailSent, pendingState.banner)
        assertEquals("", pendingState.form.password)
        assertEquals(1, repo.verificationEmailSendCount)

        // Still unverified after reload -> stays blocked on VerifyEmail
        viewModel.onRefreshVerificationStatus()
        advanceUntilIdle()
        assertEquals(AppDestination.VerifyEmail, viewModel.uiState.value.destination)
        assertEquals(AuthBannerMessage.VerificationNotConfirmedYet, viewModel.uiState.value.banner)

        // Verified on auth provider -> reload unlocks InitialBlack
        repo.markCurrentUserVerified(true)
        viewModel.onRefreshVerificationStatus()
        advanceUntilIdle()
        assertEquals(AppDestination.InitialBlack, viewModel.uiState.value.destination)
        assertNull(viewModel.uiState.value.banner)
    }

    @Test
    fun registration_whenInitialVerificationDispatchFails_staysOnVerifyScreenWithError() = runTest {
        val repo = FakeAuthRepository(
            initialVerificationError = AuthError.NetworkError,
        )
        val viewModel = TharionFlowViewModel(repo, resendCooldownDurationSeconds = 0)
        viewModel.onSplashAnimationComplete()
        viewModel.onFullNameChanged("Alex Morgan")
        viewModel.onMobileNumberChanged("+1 555 014 8920")
        viewModel.onEmailChanged("alex@domain.com")
        viewModel.onContinueFromIdentity()
        viewModel.onPasswordChanged("Tharion2026")
        viewModel.onSubmitRegistration()
        advanceUntilIdle()

        assertEquals(AppDestination.VerifyEmail, viewModel.uiState.value.destination)
        assertEquals(AuthBannerMessage.Error(AuthError.NetworkError), viewModel.uiState.value.banner)
    }

    @Test
    fun login_blocksUnverifiedUsersAndAllowsVerifiedUsers() = runTest {
        val repo = FakeAuthRepository(
            existingUser = AuthUser(
                uid = "uid-1",
                email = "alex@domain.com",
                displayName = "Alex Morgan",
                isEmailVerified = false,
            ),
            signInStartsVerified = false,
        )
        repo.currentSessionUser = null // Start signed out
        val viewModel = TharionFlowViewModel(repo, resendCooldownDurationSeconds = 0)
        viewModel.onSplashAnimationComplete()
        viewModel.onSwitchAuthMode(AuthMode.LOGIN)

        viewModel.onEmailChanged("alex@domain.com")
        viewModel.onPasswordChanged("Tharion2026")
        viewModel.onSubmitLogin()
        advanceUntilIdle()

        assertEquals(AppDestination.VerifyEmail, viewModel.uiState.value.destination)
        assertEquals(AuthBannerMessage.VerificationNotConfirmedYet, viewModel.uiState.value.banner)

        viewModel.onSignOut()
        assertEquals(AppDestination.Auth, viewModel.uiState.value.destination)
        assertEquals(AuthMode.LOGIN, viewModel.uiState.value.authMode)

        repo.signInStartsVerified = true
        viewModel.onEmailChanged("alex@domain.com")
        viewModel.onPasswordChanged("Tharion2026")
        viewModel.onSubmitLogin()
        advanceUntilIdle()

        assertEquals(AppDestination.InitialBlack, viewModel.uiState.value.destination)
    }

    @Test
    fun sessionRestore_preventsUnverifiedBypassOnRestart() = runTest {
        val repo = FakeAuthRepository(
            existingUser = AuthUser(
                uid = "uid-unverified",
                email = "unverified@domain.com",
                displayName = "Sam",
                isEmailVerified = false,
            ),
        )
        val viewModel = TharionFlowViewModel(repo, resendCooldownDurationSeconds = 0)
        advanceUntilIdle()
        viewModel.onSplashAnimationComplete()

        assertEquals(AppDestination.VerifyEmail, viewModel.uiState.value.destination)
    }

    @Test
    fun sessionRestore_grantsVerifiedUserAccessAfterReload() = runTest {
        val repo = FakeAuthRepository(
            existingUser = AuthUser(
                uid = "uid-verified",
                email = "verified@domain.com",
                displayName = "Jordan",
                isEmailVerified = true,
            ),
        )
        val viewModel = TharionFlowViewModel(repo, resendCooldownDurationSeconds = 0)
        advanceUntilIdle()
        viewModel.onSplashAnimationComplete()

        assertEquals(AppDestination.InitialBlack, viewModel.uiState.value.destination)
    }

    @Test
    fun sessionRestore_offlineReloadNeverBypassesVerification() = runTest {
        val repo = FakeAuthRepository(
            existingUser = AuthUser(
                uid = "uid-cached",
                email = "cached@domain.com",
                displayName = "Jordan",
                isEmailVerified = true,
            ),
            reloadError = AuthError.NetworkError,
        )
        val viewModel = TharionFlowViewModel(repo, resendCooldownDurationSeconds = 0)
        advanceUntilIdle()
        viewModel.onSplashAnimationComplete()

        assertEquals(AppDestination.VerifyEmail, viewModel.uiState.value.destination)
        assertEquals(AuthBannerMessage.Error(AuthError.NetworkError), viewModel.uiState.value.banner)
    }

    @Test
    fun passwordReset_validatesEmailAndDisplaysNeutralConfirmation() = runTest {
        val repo = FakeAuthRepository()
        val viewModel = TharionFlowViewModel(repo, resendCooldownDurationSeconds = 0)
        viewModel.onSplashAnimationComplete()
        viewModel.onSwitchAuthMode(AuthMode.RESET_PASSWORD)

        viewModel.onSubmitPasswordReset()
        assertEquals(EmailError.REQUIRED, viewModel.uiState.value.errors.email)

        viewModel.onEmailChanged("alex@domain.com")
        viewModel.onSubmitPasswordReset()
        advanceUntilIdle()

        assertEquals(AuthBannerMessage.PasswordResetEmailSent, viewModel.uiState.value.banner)
        assertEquals(1, repo.resetPasswordSendCount)
    }

    @Test
    fun passwordRules_evaluateCorrectly() {
        val rules = AuthValidator.evaluatePasswordRules("Alpha99x")
        assertTrue(rules.allMet)
    }

    @Test
    fun localDevMode_registrationValidatesEntersAppAndNeverVerifiesEmail() = runTest {
        val repo = com.example.auth.LocalDevAuthRepository()
        val viewModel = TharionFlowViewModel(repo, resendCooldownDurationSeconds = 0)
        viewModel.onSplashAnimationComplete()

        viewModel.onFullNameChanged("Alex Morgan")
        viewModel.onMobileNumberChanged("+1 555 014 8920")
        viewModel.onEmailChanged("alex@tharion.ai")
        viewModel.onContinueFromIdentity()
        viewModel.onPasswordChanged("Tharion2026")
        viewModel.onSubmitRegistration()
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(AppDestination.InitialBlack, state.destination)
        assertEquals("", state.form.password)
        assertEquals("Alex Morgan", state.currentUser?.displayName)
        assertEquals("alex@tharion.ai", state.currentUser?.email)
        assertEquals(false, state.currentUser?.isEmailVerified)
        assertNull(state.banner)
    }

    @Test
    fun localDevMode_passwordResetReportsUnavailableHonestly() = runTest {
        val repo = com.example.auth.LocalDevAuthRepository()
        val viewModel = TharionFlowViewModel(repo, resendCooldownDurationSeconds = 0)
        viewModel.onSplashAnimationComplete()
        viewModel.onSwitchAuthMode(AuthMode.RESET_PASSWORD)

        viewModel.onEmailChanged("alex@tharion.ai")
        viewModel.onSubmitPasswordReset()
        advanceUntilIdle()

        assertEquals(AuthBannerMessage.LocalDevAuthUnavailable, viewModel.uiState.value.banner)
    }

    @Test
    fun localDevMode_signOutClearsInMemorySessionAndLoginEntersApp() = runTest {
        val repo = com.example.auth.LocalDevAuthRepository()
        val viewModel = TharionFlowViewModel(repo, resendCooldownDurationSeconds = 0)
        viewModel.onSplashAnimationComplete()
        viewModel.onSwitchAuthMode(AuthMode.LOGIN)

        viewModel.onEmailChanged("alex@tharion.ai")
        viewModel.onPasswordChanged("Tharion2026")
        viewModel.onSubmitLogin()
        advanceUntilIdle()

        assertEquals(AppDestination.InitialBlack, viewModel.uiState.value.destination)
        assertEquals(false, viewModel.uiState.value.currentUser?.isEmailVerified)

        viewModel.onSignOut()
        assertNull(repo.getCurrentUser())
        assertEquals(AppDestination.Auth, viewModel.uiState.value.destination)
    }

    private class FakeAuthRepository(
        existingUser: AuthUser? = null,
        var signInStartsVerified: Boolean = false,
        var reloadError: AuthError? = null,
        var initialVerificationError: AuthError? = null,
    ) : AuthRepository {
        var currentSessionUser: AuthUser? = existingUser
        var verificationEmailSendCount = 0
        var resetPasswordSendCount = 0

        fun markCurrentUserVerified(verified: Boolean) {
            currentSessionUser = currentSessionUser?.copy(isEmailVerified = verified)
        }

        override fun isConfigured(): Boolean = true

        override fun getCurrentUser(): AuthUser? = currentSessionUser

        override suspend fun registerWithEmail(
            fullName: String,
            email: String,
            password: String,
        ): AuthResult<RegistrationOutcome> {
            val newUser = AuthUser(
                uid = "uid-new",
                email = email,
                displayName = fullName,
                isEmailVerified = false,
            )
            currentSessionUser = newUser
            return if (initialVerificationError != null) {
                AuthResult.Success(
                    RegistrationOutcome(
                        user = newUser,
                        verificationEmailSent = false,
                        verificationError = initialVerificationError,
                    ),
                )
            } else {
                verificationEmailSendCount++
                AuthResult.Success(
                    RegistrationOutcome(
                        user = newUser,
                        verificationEmailSent = true,
                    ),
                )
            }
        }

        override suspend fun signInWithEmail(
            email: String,
            password: String,
        ): AuthResult<AuthUser> {
            val user = AuthUser(
                uid = "uid-login",
                email = email,
                displayName = "Alex Morgan",
                isEmailVerified = signInStartsVerified,
            )
            currentSessionUser = user
            return AuthResult.Success(user)
        }

        override suspend fun reloadCurrentUser(): AuthResult<AuthUser?> {
            reloadError?.let { return AuthResult.Failure(it) }
            return AuthResult.Success(currentSessionUser)
        }

        override suspend fun sendEmailVerification(): AuthResult<Unit> {
            verificationEmailSendCount++
            return AuthResult.Success(Unit)
        }

        override suspend fun sendPasswordResetEmail(email: String): AuthResult<Unit> {
            resetPasswordSendCount++
            return AuthResult.Success(Unit)
        }

        override fun signOut() {
            currentSessionUser = null
        }
    }
}
