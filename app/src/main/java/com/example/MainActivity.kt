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
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.state.AppDestination
import com.example.state.TharionFlowViewModel
import com.example.ui.motion.MotionTokens
import com.example.ui.motion.rememberPrefersReducedMotion
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.InitialBlackScreen
import com.example.ui.screens.SplashScreen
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
private fun TharionApp(
    viewModel: TharionFlowViewModel = viewModel(),
) {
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
                step = uiState.authStep,
                form = uiState.form,
                errors = uiState.errors,
                onFullNameChanged = viewModel::onFullNameChanged,
                onMobileNumberChanged = viewModel::onMobileNumberChanged,
                onEmailChanged = viewModel::onEmailChanged,
                onPasswordChanged = viewModel::onPasswordChanged,
                onTogglePasswordVisibility = viewModel::onTogglePasswordVisibility,
                onContinueFromIdentity = viewModel::onContinueFromIdentity,
                onBackToIdentity = viewModel::onBackToIdentity,
                onSubmitPassword = viewModel::onSubmitPassword,
            )

            AppDestination.InitialBlack -> InitialBlackScreen()
        }
    }
}
