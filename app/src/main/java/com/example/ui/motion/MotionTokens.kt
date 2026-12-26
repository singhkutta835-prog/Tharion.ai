package com.example.ui.motion

import android.provider.Settings
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

/**
 * Centralized motion language for THARION.AI Phase 1.
 * Every animation uses GPU-friendly transforms, alpha, or draw-phase clips.
 */
object MotionTokens {
    /** Primary editorial deceleration curve matching spec reference cubic-bezier(0.22, 1, 0.36, 1). */
    val EaseOutQuint = CubicBezierEasing(0.22f, 1f, 0.36f, 1f)

    /** Restrained exit curve for smooth departure without snap or drag. */
    val EaseInOutRefined = CubicBezierEasing(0.4f, 0f, 0.2f, 1f)

    /** Splash screen timeline (milliseconds). */
    const val SPLASH_INITIAL_DELAY_MS = 180L
    const val SPLASH_LOGO_DURATION_MS = 1050
    const val SPLASH_WORDMARK_START_DELAY_MS = 980L
    const val SPLASH_WORDMARK_DURATION_MS = 780
    const val SPLASH_FOOTER_DELAY_MS = 260L
    const val SPLASH_FOOTER_DURATION_MS = 650
    const val SPLASH_HOLD_AFTER_SETTLE_MS = 620L

    /** Reduced-motion splash timing (milliseconds). */
    const val SPLASH_REDUCED_FADE_MS = 380
    const val SPLASH_REDUCED_HOLD_MS = 520L

    /** Screen-to-screen transitions. */
    const val SCREEN_TRANSITION_ENTER_MS = 520
    const val SCREEN_TRANSITION_EXIT_MS = 340

    /** Horizontal Auth Step 1 <-> Step 2 transition. */
    const val AUTH_STEP_ENTER_MS = 480
    const val AUTH_STEP_EXIT_MS = 420
    const val AUTH_STEP_MAX_BLUR_DP = 2.5f

    /** Form micro-interactions. */
    const val INPUT_BORDER_MS = 200
    const val ERROR_REVEAL_MS = 240
    const val STEP_INDICATOR_MS = 380
}

/**
 * Detects whether the user has enabled reduced-motion / disabled system animations
 * via Android's animator duration scale setting.
 */
@Composable
fun rememberPrefersReducedMotion(): Boolean {
    val context = LocalContext.current
    return remember(context) {
        runCatching {
            val scale = Settings.Global.getFloat(
                context.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1f,
            )
            scale <= 0f
        }.getOrDefault(false)
    }
}
