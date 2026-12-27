package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MarkEmailUnread
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.R
import com.example.state.AuthBannerMessage
import com.example.ui.components.TharionLogoMark
import com.example.ui.components.TharionPrimaryButton
import com.example.ui.components.TharionStatusBanner
import com.example.ui.theme.TharionAtmosphereRight
import com.example.ui.theme.TharionAtmosphereTop
import com.example.ui.theme.TharionBlack
import com.example.ui.theme.TharionBorderMuted
import com.example.ui.theme.TharionBorderSubtle
import com.example.ui.theme.TharionLavender
import com.example.ui.theme.TharionLavenderTint
import com.example.ui.theme.TharionSurfaceElevated
import com.example.ui.theme.TharionTextBrand
import com.example.ui.theme.TharionTextPrimary
import com.example.ui.theme.TharionTextSecondary
import com.example.ui.theme.TharionTextTertiary
import com.example.ui.theme.TharionTypeTokens

/**
 * Dedicated email-verification gate rendered in THARION.AI's dark obsidian identity.
 * Keeps unverified accounts strictly blocked from protected screens until the active
 * auth provider confirms `isEmailVerified == true` after reload().
 */
@Composable
fun VerifyEmailScreen(
    email: String,
    isLoading: Boolean,
    banner: AuthBannerMessage?,
    resendCooldownSeconds: Int,
    onRefreshVerification: (silentIfUnverified: Boolean) -> Unit,
    onResendVerificationEmail: () -> Unit,
    onSignOut: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    var didPause by remember { mutableStateOf(false) }

    // Silently re-check verification status when returning from an email app.
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE -> didPause = true
                Lifecycle.Event.ON_RESUME -> {
                    if (didPause) {
                        didPause = false
                        onRefreshVerification(true)
                    }
                }
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    val scrollState = rememberScrollState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(TharionBlack)
            .drawBehind {
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(TharionAtmosphereTop, Color.Transparent),
                        center = Offset(size.width * 0.14f, 0f),
                        radius = size.width * 0.95f,
                    ),
                )
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(TharionAtmosphereRight, Color.Transparent),
                        center = Offset(size.width * 0.96f, size.height * 0.08f),
                        radius = size.width * 0.85f,
                    ),
                )
            }
            .testTag("verify_email_screen"),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 460.dp)
                    .padding(top = 18.dp, bottom = 28.dp),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TharionLogoMark(
                        size = 34.dp,
                        showDepthElevation = true,
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = stringResource(R.string.brand_name),
                        style = TharionTypeTokens.HeaderWordmark,
                        color = TharionTextBrand,
                    )
                }

                Spacer(modifier = Modifier.height(44.dp))

                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(TharionSurfaceElevated)
                        .border(
                            width = 1.dp,
                            color = TharionBorderSubtle,
                            shape = RoundedCornerShape(16.dp),
                        )
                        .background(TharionLavenderTint),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.MarkEmailUnread,
                        contentDescription = stringResource(R.string.cd_verify_email_icon),
                        tint = TharionLavender,
                        modifier = Modifier.size(26.dp),
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = stringResource(R.string.verify_email_title),
                    style = MaterialTheme.typography.displayMedium,
                    color = TharionTextPrimary,
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = stringResource(R.string.verify_email_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = TharionTextSecondary,
                )

                if (email.isNotBlank()) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.medium)
                            .background(TharionSurfaceElevated)
                            .border(
                                width = 1.dp,
                                color = TharionBorderSubtle,
                                shape = MaterialTheme.shapes.medium,
                            )
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                    ) {
                        Text(
                            text = email,
                            style = TharionTypeTokens.InputText.copy(fontWeight = FontWeight.Medium),
                            color = TharionTextPrimary,
                            modifier = Modifier.testTag("verify_email_address"),
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = stringResource(R.string.verify_email_spam_hint),
                    style = TharionTypeTokens.HelperCaption,
                    color = TharionTextTertiary,
                )

                Spacer(modifier = Modifier.height(20.dp))

                TharionStatusBanner(
                    banner = banner,
                    testTag = "verify_email_banner",
                )

                Spacer(modifier = Modifier.height(28.dp))

                TharionPrimaryButton(
                    text = stringResource(R.string.action_check_verification),
                    onClick = { onRefreshVerification(false) },
                    isLoading = isLoading,
                    testTag = "button_refresh_verification",
                )

                Spacer(modifier = Modifier.height(14.dp))

                val canResend = !isLoading && resendCooldownSeconds == 0
                OutlinedButton(
                    onClick = onResendVerificationEmail,
                    enabled = canResend,
                    shape = RoundedCornerShape(percent = 50),
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (canResend) TharionBorderMuted else TharionBorderSubtle,
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = TharionTextPrimary,
                        disabledContentColor = TharionTextTertiary,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 52.dp)
                        .testTag("button_resend_verification"),
                ) {
                    Text(
                        text = if (resendCooldownSeconds > 0) {
                            stringResource(R.string.action_resend_cooldown, resendCooldownSeconds)
                        } else {
                            stringResource(R.string.action_resend_verification)
                        },
                        style = TharionTypeTokens.ButtonLabel,
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                ) {
                    TextButton(
                        onClick = onSignOut,
                        enabled = !isLoading,
                        modifier = Modifier
                            .defaultMinSize(minHeight = 48.dp)
                            .testTag("button_verify_sign_out"),
                    ) {
                        Text(
                            text = stringResource(R.string.action_sign_out),
                            style = TharionTypeTokens.InputLabel,
                            color = TharionTextSecondary,
                        )
                    }
                }
            }
        }
    }
}
