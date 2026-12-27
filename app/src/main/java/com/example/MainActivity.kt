package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.auth.FirebaseAuthRepository
import com.example.state.AppDestination
import com.example.state.TharionFlowViewModel
import com.example.ui.motion.MotionTokens
import com.example.ui.motion.rememberPrefersReducedMotion
import com.example.ui.dashboard.DashboardHost
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.VerifyEmailScreen
import com.example.ui.theme.TharionBlack
import com.example.ui.theme.TharionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.BLACK),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.BLACK),
        )
        setContent {
            TharionTheme {
                TharionApp()
            }
        }
    }
}

@Composable
private fun TharionApp() {
    val context = LocalContext.current
    val authRepository = remember(context.applicationContext) {
        FirebaseAuthRepository(context.applicationContext)
    }
    val factory = remember(authRepository) {
        TharionFlowViewModel.factory(authRepository)
    }
    val viewModel: TharionFlowViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val prefersReducedMotion = rememberPrefersReducedMotion()

    AnimatedContent(
        targetState = uiState.destination,
        transitionSpec = {
            if (prefersReducedMotion) {
                fadeIn(animationSpec = tween(durationMillis = 180)) togetherWith
                    fadeOut(animationSpec = tween(durationMillis = 140))
            } else {
                when (targetState) {
                    AppDestination.InitialBlack -> {
                        fadeIn(
                            animationSpec = tween(
                                durationMillis = 480,
                                easing = MotionTokens.EaseInOutRefined,
                            ),
                        ) togetherWith fadeOut(
                            animationSpec = tween(
                                durationMillis = 420,
                                easing = MotionTokens.EaseInOutRefined,
                            ),
                        )
                    }
                    else -> {
                        (fadeIn(
                            animationSpec = tween(
                                durationMillis = MotionTokens.SCREEN_TRANSITION_ENTER_MS,
                                easing = MotionTokens.EaseOutQuint,
                            ),
                        ) + scaleIn(
                            initialScale = 0.985f,
                            animationSpec = tween(
                                durationMillis = MotionTokens.SCREEN_TRANSITION_ENTER_MS,
                                easing = MotionTokens.EaseOutQuint,
                            ),
                        )) togetherWith fadeOut(
                            animationSpec = tween(
                                durationMillis = MotionTokens.SCREEN_TRANSITION_EXIT_MS,
                                easing = MotionTokens.EaseInOutRefined,
                            ),
                        )
                    }
                }
            }
        },
        modifier = Modifier
            .fillMaxSize()
            .background(TharionBlack),
        label = "tharion_destination_transition",
    ) { destination ->
        when (destination) {
            AppDestination.Splash -> SplashScreen(
                onSequenceComplete = viewModel::onSplashAnimationComplete,
            )

            AppDestination.Auth -> AuthScreen(
                mode = uiState.authMode,
                step = uiState.authStep,
                form = uiState.form,
                errors = uiState.errors,
                isLoading = uiState.isLoading,
                banner = uiState.banner,
                onSwitchMode = viewModel::onSwitchAuthMode,
                onFullNameChanged = viewModel::onFullNameChanged,
                onMobileNumberChanged = viewModel::onMobileNumberChanged,
                onEmailChanged = viewModel::onEmailChanged,
                onPasswordChanged = viewModel::onPasswordChanged,
                onTogglePasswordVisibility = viewModel::onTogglePasswordVisibility,
                onContinueFromIdentity = viewModel::onContinueFromIdentity,
                onBackToIdentity = viewModel::onBackToIdentity,
                onSubmitRegistration = viewModel::onSubmitRegistration,
                onSubmitLogin = viewModel::onSubmitLogin,
                onSubmitPasswordReset = viewModel::onSubmitPasswordReset,
            )

            AppDestination.VerifyEmail -> VerifyEmailScreen(
                email = uiState.currentUser?.email.orEmpty(),
                isLoading = uiState.isLoading,
                banner = uiState.banner,
                resendCooldownSeconds = uiState.resendCooldownSeconds,
                onRefreshVerification = viewModel::onRefreshVerificationStatus,
                onResendVerificationEmail = viewModel::onResendVerificationEmail,
                onSignOut = viewModel::onSignOut,
            )

            AppDestination.InitialBlack -> DashboardHost(
                currentUser = uiState.currentUser,
                onSignOut = viewModel::onSignOut,
            )
        }
    }
}
