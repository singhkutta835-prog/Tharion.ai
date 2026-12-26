package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import com.example.R
import com.example.ui.components.TharionLogoMark
import com.example.ui.motion.MotionTokens
import com.example.ui.motion.rememberPrefersReducedMotion
import com.example.ui.theme.TharionBlack
import com.example.ui.theme.TharionFooterText
import com.example.ui.theme.TharionTextBrand
import com.example.ui.theme.TharionTypeTokens
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Screen One — Minimal, premium THARION.AI splash sequence.
 *
 * Strictly contains only:
 * 1. Supplied THARION.AI emblem on a whitish dimensional Apple-style squircle.
 * 2. Left-to-right animated THARION.AI brand wordmark beneath it (~80% final opacity).
 * 3. Extremely understated footer credit at the absolute bottom.
 */
@Composable
fun SplashScreen(
    onSequenceComplete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val prefersReducedMotion = rememberPrefersReducedMotion()
    val density = LocalDensity.current

    val logoProgress = remember { Animatable(0f) }
    val wordmarkProgress = remember { Animatable(0f) }
    val footerAlpha = remember { Animatable(0f) }

    LaunchedEffect(prefersReducedMotion) {
        if (prefersReducedMotion) {
            launch {
                logoProgress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = MotionTokens.SPLASH_REDUCED_FADE_MS),
                )
            }
            launch {
                wordmarkProgress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = MotionTokens.SPLASH_REDUCED_FADE_MS),
                )
            }
            launch {
                footerAlpha.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = MotionTokens.SPLASH_REDUCED_FADE_MS),
                )
            }
            delay(MotionTokens.SPLASH_REDUCED_FADE_MS.toLong() + MotionTokens.SPLASH_REDUCED_HOLD_MS)
        } else {
            delay(MotionTokens.SPLASH_INITIAL_DELAY_MS)

            val logoJob = launch {
                logoProgress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(
                        durationMillis = MotionTokens.SPLASH_LOGO_DURATION_MS,
                        easing = MotionTokens.EaseOutQuint,
                    ),
                )
            }

            launch {
                delay(MotionTokens.SPLASH_FOOTER_DELAY_MS)
                footerAlpha.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(
                        durationMillis = MotionTokens.SPLASH_FOOTER_DURATION_MS,
                        easing = MotionTokens.EaseInOutRefined,
                    ),
                )
            }

            val wordmarkJob = launch {
                delay(MotionTokens.SPLASH_WORDMARK_START_DELAY_MS)
                wordmarkProgress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(
                        durationMillis = MotionTokens.SPLASH_WORDMARK_DURATION_MS,
                        easing = MotionTokens.EaseOutQuint,
                    ),
                )
            }

            logoJob.join()
            wordmarkJob.join()
            delay(MotionTokens.SPLASH_HOLD_AFTER_SETTLE_MS)
        }

        onSequenceComplete()
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(TharionBlack)
            .testTag("splash_screen"),
    ) {
        val responsiveLogoSize = (min(maxWidth, maxHeight) * 0.28f).coerceIn(96.dp, 136.dp)
        val verticalTravelPx = with(density) {
            if (prefersReducedMotion) 0f else (maxHeight * 0.14f).coerceIn(84.dp, 136.dp).toPx()
        }
        val wordmarkDriftPx = with(density) {
            if (prefersReducedMotion) 0f else 10.dp.toPx()
        }
        val wordmarkOffsetY = (responsiveLogoSize / 2) + 28.dp

        // 1. THARION.AI logo anchored at the exact visual center of the viewport
        TharionLogoMark(
            size = responsiveLogoSize,
            showDepthElevation = true,
            modifier = Modifier
                .align(Alignment.Center)
                .graphicsLayer {
                    val p = logoProgress.value
                    alpha = p.coerceIn(0f, 1f)
                    translationY = (1f - p) * verticalTravelPx
                    val scale = if (prefersReducedMotion) 1f else 0.94f + (0.06f * p)
                    scaleX = scale
                    scaleY = scale
                }
                .testTag("splash_logo"),
        )

        // 2. Brand wordmark positioned beneath the centered logo, revealed left -> right
        Text(
            text = stringResource(R.string.brand_name),
            style = TharionTypeTokens.SplashWordmark,
            color = TharionTextBrand, // ~80% final white opacity
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.Center)
                .offset(y = wordmarkOffsetY)
                .graphicsLayer {
                    val p = wordmarkProgress.value
                    alpha = p.coerceIn(0f, 1f)
                    translationX = -(1f - p) * wordmarkDriftPx
                }
                .drawWithContent {
                    val revealFraction = if (prefersReducedMotion) 1f else wordmarkProgress.value
                    clipRect(right = size.width * revealFraction) {
                        this@drawWithContent.drawContent()
                    }
                }
                .testTag("splash_wordmark"),
        )

        // 3. Extremely understated footer credit at absolute bottom
        Text(
            text = stringResource(R.string.splash_footer),
            style = TharionTypeTokens.FooterCredit,
            color = TharionFooterText,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 22.dp, start = 24.dp, end = 24.dp)
                .graphicsLayer {
                    alpha = footerAlpha.value.coerceIn(0f, 1f)
                }
                .testTag("splash_footer"),
        )
    }
}
