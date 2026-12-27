package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.auth.AuthError
import com.example.state.AuthBannerMessage
import com.example.ui.motion.MotionTokens
import com.example.ui.theme.TharionBorderSubtle
import com.example.ui.theme.TharionError
import com.example.ui.theme.TharionErrorBorder
import com.example.ui.theme.TharionLavender
import com.example.ui.theme.TharionSuccess
import com.example.ui.theme.TharionSurfaceElevated
import com.example.ui.theme.TharionTextSecondary
import com.example.ui.theme.TharionTypeTokens

/**
 * Restrained dark inline feedback banner matching THARION.AI's obsidian styling.
 */
@Composable
fun TharionStatusBanner(
    banner: AuthBannerMessage?,
    modifier: Modifier = Modifier,
    testTag: String = "auth_status_banner",
) {
    AnimatedVisibility(
        visible = banner != null,
        enter = fadeIn(tween(MotionTokens.ERROR_REVEAL_MS)) +
            expandVertically(tween(MotionTokens.ERROR_REVEAL_MS)),
        exit = fadeOut(tween(MotionTokens.ERROR_REVEAL_MS)) +
            shrinkVertically(tween(MotionTokens.ERROR_REVEAL_MS)),
        modifier = modifier,
    ) {
        if (banner != null) {
            val isError = banner is AuthBannerMessage.Error
            val isInfo = banner is AuthBannerMessage.VerificationNotConfirmedYet ||
                banner is AuthBannerMessage.LocalDevAuthUnavailable
            val accentColor = when {
                isError -> TharionError
                isInfo -> TharionLavender
                else -> TharionSuccess
            }
            val borderColor = when {
                isError -> TharionErrorBorder.copy(alpha = 0.65f)
                isInfo -> TharionLavender.copy(alpha = 0.45f)
                else -> TharionSuccess.copy(alpha = 0.42f)
            }
            val icon = when {
                isError -> Icons.Outlined.ErrorOutline
                isInfo -> Icons.Outlined.Info
                else -> Icons.Outlined.CheckCircle
            }
            val shape = MaterialTheme.shapes.medium

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape)
                    .background(TharionSurfaceElevated)
                    .border(
                        width = 1.dp,
                        color = if (isError || isInfo) borderColor else TharionBorderSubtle.copy(alpha = 0.9f),
                        shape = shape,
                    )
                    .padding(horizontal = 14.dp, vertical = 12.dp)
                    .testTag(testTag),
                verticalAlignment = Alignment.Top,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier
                        .padding(top = 1.dp)
                        .size(18.dp),
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = resolveBannerText(banner),
                    style = TharionTypeTokens.HelperCaption,
                    color = if (isError) TharionError else TharionTextSecondary,
                )
            }
        }
    }
}

@Composable
private fun resolveBannerText(banner: AuthBannerMessage): String = when (banner) {
    is AuthBannerMessage.VerificationEmailSent -> stringResource(R.string.banner_verification_sent)
    is AuthBannerMessage.VerificationNotConfirmedYet -> stringResource(R.string.banner_verification_not_confirmed)
    is AuthBannerMessage.PasswordResetEmailSent -> stringResource(R.string.banner_reset_sent)
    is AuthBannerMessage.LocalDevAuthUnavailable -> stringResource(R.string.banner_local_dev_unavailable)
    is AuthBannerMessage.Error -> resolveAuthErrorText(banner.error)
}

@Composable
private fun resolveAuthErrorText(error: AuthError): String = when (error) {
    AuthError.InvalidCredentials -> stringResource(R.string.error_auth_invalid_credentials)
    AuthError.EmailAlreadyInUse -> stringResource(R.string.error_auth_email_in_use)
    AuthError.WeakPassword -> stringResource(R.string.error_auth_weak_password)
    AuthError.InvalidEmail -> stringResource(R.string.error_auth_invalid_email)
    AuthError.TooManyRequests -> stringResource(R.string.error_auth_too_many_requests)
    AuthError.NetworkError -> stringResource(R.string.error_auth_network)
    AuthError.UserDisabled -> stringResource(R.string.error_auth_user_disabled)
    AuthError.OperationNotAllowed -> stringResource(R.string.error_auth_operation_not_allowed)
    AuthError.NotConfigured -> stringResource(R.string.error_auth_not_configured)
    AuthError.SessionExpired -> stringResource(R.string.error_auth_session_expired)
    is AuthError.Unknown -> stringResource(R.string.error_auth_unknown)
}
