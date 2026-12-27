package com.example.ui.dashboard.screens

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.dashboard.components.TharionStatusPill
import com.example.ui.dashboard.components.TharionSurfaceCard
import com.example.ui.motion.MotionTokens
import com.example.ui.motion.rememberPrefersReducedMotion
import com.example.ui.theme.TharionAiSignatureBorder
import com.example.ui.theme.TharionAiSignatureTint
import com.example.ui.theme.TharionAiSignatureYellow
import com.example.ui.theme.TharionHairline
import com.example.ui.theme.TharionInkMuted
import com.example.ui.theme.TharionInkPrimary
import com.example.ui.theme.TharionInkSecondary
import com.example.ui.theme.TharionPanelBorder
import com.example.ui.theme.TharionPanelPrimary
import com.example.ui.theme.TharionSpacing
import com.example.ui.theme.TharionTypeTokens

/**
 * Dedicated UNDER CONSTRUCTION destination for Tharion AI.
 * Strictly zero chatbot UI, zero input boxes, zero simulated AI outputs.
 * Signature yellow is scoped exclusively to the calm breathing identity emblem and badge.
 */
@Composable
fun TharionAiScreen(
    scrollState: ScrollState,
    modifier: Modifier = Modifier,
) {
    val prefersReducedMotion = rememberPrefersReducedMotion()
    val pulseScale: Float
    val ringAlpha: Float
    if (prefersReducedMotion) {
        pulseScale = 1f
        ringAlpha = 0.25f
    } else {
        val transition = rememberInfiniteTransition(label = "tharion_ai_breathing")
        val animatedScale by transition.animateFloat(
            initialValue = 0.96f,
            targetValue = 1.04f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 2800, easing = MotionTokens.EaseInOutRefined),
                repeatMode = RepeatMode.Reverse,
            ),
            label = "ai_halo_scale",
        )
        val animatedAlpha by transition.animateFloat(
            initialValue = 0.14f,
            targetValue = 0.34f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 2800, easing = MotionTokens.EaseInOutRefined),
                repeatMode = RepeatMode.Reverse,
            ),
            label = "ai_halo_alpha",
        )
        pulseScale = animatedScale
        ringAlpha = animatedAlpha
    }

    val plannedItems = listOf(
        stringResource(R.string.ai_spec_item_1),
        stringResource(R.string.ai_spec_item_2),
        stringResource(R.string.ai_spec_item_3),
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .testTag("tharion_ai_screen"),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp)
                .padding(horizontal = TharionSpacing.ScreenHorizontal),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.height(36.dp))

            Box(
                modifier = Modifier.size(104.dp),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .scale(pulseScale)
                        .alpha(ringAlpha)
                        .clip(CircleShape)
                        .background(TharionAiSignatureTint)
                        .border(1.dp, TharionAiSignatureYellow, CircleShape),
                )
                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .clip(CircleShape)
                        .background(TharionAiSignatureTint)
                        .border(1.dp, TharionAiSignatureBorder, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = stringResource(R.string.ai_screen_title),
                        tint = TharionAiSignatureYellow,
                        modifier = Modifier.size(30.dp),
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            TharionStatusPill(
                label = stringResource(R.string.ai_badge_under_construction),
                isSignatureYellow = true,
                modifier = Modifier.testTag("ai_under_construction_badge"),
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(R.string.ai_headline),
                style = TharionTypeTokens.ScreenHeading,
                color = TharionInkPrimary,
                textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = stringResource(R.string.ai_body),
                style = TharionTypeTokens.BodySecondary,
                color = TharionInkSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp),
            )

            Spacer(modifier = Modifier.height(28.dp))

            TharionSurfaceCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = TharionPanelPrimary,
                borderColor = TharionPanelBorder,
                cornerRadius = 18.dp,
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = stringResource(R.string.ai_spec_label),
                        style = TharionTypeTokens.SectionOverline,
                        color = TharionInkMuted,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                    )
                    HorizontalDivider(thickness = 0.75.dp, color = TharionHairline)
                    plannedItems.forEachIndexed { index, item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(TharionAiSignatureYellow.copy(alpha = 0.6f)),
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = item,
                                    style = TharionTypeTokens.MarketLabel,
                                    color = TharionInkSecondary,
                                )
                            }
                            TharionStatusPill(label = "Pending")
                        }
                        if (index < plannedItems.lastIndex) {
                            HorizontalDivider(thickness = 0.75.dp, color = TharionHairline)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
