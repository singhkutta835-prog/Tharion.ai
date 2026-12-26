package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.motion.MotionTokens
import com.example.ui.theme.TharionCtaBackground
import com.example.ui.theme.TharionCtaContent
import com.example.ui.theme.TharionCtaDisabledBg
import com.example.ui.theme.TharionCtaDisabledContent
import com.example.ui.theme.TharionTypeTokens

/**
 * High-contrast pill primary button inspired by the reference visual hierarchy:
 * crisp pure white surface with deep obsidian typography, restrained press feedback,
 * and an integrated loading state to prevent duplicate submissions.
 */
@Composable
fun TharionPrimaryButton(
    text: String,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
) {
    val isInteractive = enabled && !isLoading
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed && isInteractive) 0.985f else 1f,
        animationSpec = tween(durationMillis = 120, easing = MotionTokens.EaseOutQuint),
        label = "cta_press_scale",
    )

    Button(
        onClick = onClick,
        enabled = isInteractive,
        interactionSource = interactionSource,
        shape = RoundedCornerShape(percent = 50),
        colors = ButtonDefaults.buttonColors(
            containerColor = TharionCtaBackground,
            contentColor = TharionCtaContent,
            disabledContainerColor = if (isLoading) TharionCtaBackground.copy(alpha = 0.88f) else TharionCtaDisabledBg,
            disabledContentColor = if (isLoading) TharionCtaContent else TharionCtaDisabledContent,
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp,
            focusedElevation = 0.dp,
            hoveredElevation = 0.dp,
            disabledElevation = 0.dp,
        ),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 54.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .testTag(testTag),
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                color = TharionCtaContent,
                strokeWidth = 2.dp,
                modifier = Modifier.size(20.dp),
            )
        } else {
            Text(
                text = text,
                style = TharionTypeTokens.ButtonLabel,
            )
        }
    }
}
