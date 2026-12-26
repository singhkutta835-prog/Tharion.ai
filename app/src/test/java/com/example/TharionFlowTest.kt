package com.example

import com.example.state.AppDestination
import com.example.state.AuthStep
import com.example.state.AuthValidator
import com.example.state.EmailError
import com.example.state.FullNameError
import com.example.state.MobileError
import com.example.state.PasswordError
import com.example.state.TharionFlowViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TharionFlowTest {

    @Test
    fun splashCompletion_isGuardedAgainstDuplicateTriggers() {
        val viewModel = TharionFlowViewModel()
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
    fun identityValidation_catchesInvalidInputsAndAllowsValidProgress() {
        val viewModel = TharionFlowViewModel()
        viewModel.onSplashAnimationComplete()

        // Empty submission flags all three required fields
        viewModel.onContinueFromIdentity()
        assertEquals(AuthStep.IDENTITY, viewModel.uiState.value.authStep)
        assertEquals(FullNameError.REQUIRED, viewModel.uiState.value.errors.fullName)
        assertEquals(MobileError.REQUIRED, viewModel.uiState.value.errors.mobileNumber)
        assertEquals(EmailError.REQUIRED, viewModel.uiState.value.errors.email)

        // Malformed values flag format errors
        viewModel.onFullNameChanged("A")
        viewModel.onMobileNumberChanged("123")
        viewModel.onEmailChanged("not-an-email")
        viewModel.onContinueFromIdentity()
        assertEquals(FullNameError.TOO_SHORT, viewModel.uiState.value.errors.fullName)
        assertEquals(MobileError.INVALID_FORMAT, viewModel.uiState.value.errors.mobileNumber)
        assertEquals(EmailError.INVALID_FORMAT, viewModel.uiState.value.errors.email)

        // Valid values advance smoothly to Step 2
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
    fun backNavigation_preservesIdentityFormValues() {
        val viewModel = TharionFlowViewModel()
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
    fun passwordSubmission_validatesRulesAndClearsMemoryOnEntry() {
        val viewModel = TharionFlowViewModel()
        viewModel.onSplashAnimationComplete()
        viewModel.onFullNameChanged("Alex Morgan")
        viewModel.onMobileNumberChanged("+1 555 014 8920")
        viewModel.onEmailChanged("alex@domain.com")
        viewModel.onContinueFromIdentity()

        viewModel.onSubmitPassword()
        assertEquals(PasswordError.REQUIRED, viewModel.uiState.value.errors.password)

        viewModel.onPasswordChanged("short1")
        viewModel.onSubmitPassword()
        assertEquals(PasswordError.MIN_LENGTH, viewModel.uiState.value.errors.password)

        viewModel.onPasswordChanged("longpassword")
        viewModel.onSubmitPassword()
        assertEquals(PasswordError.MISSING_NUMBER, viewModel.uiState.value.errors.password)

        viewModel.onPasswordChanged("12345678")
        viewModel.onSubmitPassword()
        assertEquals(PasswordError.MISSING_LETTER, viewModel.uiState.value.errors.password)

        viewModel.onPasswordChanged("Tharion2026")
        viewModel.onSubmitPassword()

        val finalState = viewModel.uiState.value
        assertEquals(AppDestination.InitialBlack, finalState.destination)
        assertEquals("", finalState.form.password)
        assertEquals("", finalState.form.email)
        assertEquals("", finalState.form.fullName)
        assertEquals("", finalState.form.mobileNumber)
    }

    @Test
    fun passwordRules_evaluateCorrectly() {
        val rules = AuthValidator.evaluatePasswordRules("Alpha99x")
        assertTrue(rules.allMet)
    }
}
