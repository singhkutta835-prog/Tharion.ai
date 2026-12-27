package com.example.ui.dashboard.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.auth.AuthUser
import com.example.ui.dashboard.components.TharionSectionHeading
import com.example.ui.dashboard.components.TharionSettingsRow
import com.example.ui.dashboard.components.TharionStatusPill
import com.example.ui.dashboard.components.TharionSubScreenHeader
import com.example.ui.dashboard.components.TharionSurfaceCard
import com.example.ui.theme.TharionBlack
import com.example.ui.theme.TharionError
import com.example.ui.theme.TharionErrorBorder
import com.example.ui.theme.TharionHairline
import com.example.ui.theme.TharionInkMuted
import com.example.ui.theme.TharionInkPrimary
import com.example.ui.theme.TharionInkSecondary
import com.example.ui.theme.TharionPanelBorder
import com.example.ui.theme.TharionPanelElevated
import com.example.ui.theme.TharionPanelPrimary
import com.example.ui.theme.TharionPanelSecondary
import com.example.ui.theme.TharionSilver
import com.example.ui.theme.TharionSilverBright
import com.example.ui.theme.TharionSilverHairline
import com.example.ui.theme.TharionSpacing
import com.example.ui.theme.TharionTypeTokens

/**
 * Profile & Account Hub populated directly from the authenticated Firebase AuthUser.
 * Never fabricates user names, emails, or subscription status.
 */
@Composable
fun ProfileScreen(
    currentUser: AuthUser?,
    onOpenPremium: () -> Unit,
    onOpenAppearance: () -> Unit,
    onOpenPrivacy: () -> Unit,
    onSignOutConfirmed: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showAccountDetails by remember { mutableStateOf(false) }
    var showSignOutDialog by remember { mutableStateOf(false) }

    val displayName = currentUser?.displayName?.takeIf { it.isNotBlank() }
        ?: stringResource(R.string.profile_default_name)
    val email = currentUser?.email.orEmpty()
    val initialSource = currentUser?.displayName?.takeIf { it.isNotBlank() } ?: email
    val avatarInitial = initialSource.firstOrNull()?.uppercase().orEmpty()
    val isVerified = currentUser?.isEmailVerified == true

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(TharionBlack)
            .navigationBarsPadding()
            .testTag("profile_screen"),
    ) {
        TharionSubScreenHeader(
            title = stringResource(R.string.profile_title),
            onBackClick = onBackClick,
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 600.dp)
                    .padding(horizontal = TharionSpacing.ScreenHorizontal),
            ) {
                Spacer(modifier = Modifier.height(18.dp))

                // Identity card
                TharionSurfaceCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = TharionPanelPrimary,
                    borderColor = TharionPanelBorder,
                    cornerRadius = 20.dp,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .clip(CircleShape)
                                .background(TharionPanelElevated)
                                .border(1.dp, TharionSilverHairline, CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = avatarInitial.ifEmpty { "T" },
                                style = TharionTypeTokens.ScreenHeading,
                                color = TharionSilverBright,
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = displayName,
                                style = TharionTypeTokens.SectionHeading,
                                color = TharionInkPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            if (email.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = email,
                                    style = TharionTypeTokens.BodySecondary,
                                    color = TharionInkSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            TharionStatusPill(
                                label = if (isVerified) {
                                    stringResource(R.string.profile_status_verified)
                                } else {
                                    stringResource(R.string.profile_status_unverified)
                                },
                                isPlatinumHighlight = isVerified,
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                // Membership card (presentational only)
                TharionSectionHeading(title = stringResource(R.string.profile_section_membership))
                Spacer(modifier = Modifier.height(8.dp))
                TharionSurfaceCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("profile_premium_card"),
                    containerColor = TharionPanelSecondary,
                    borderColor = TharionSilverHairline,
                    cornerRadius = 18.dp,
                    onClick = onOpenPremium,
                ) {
                    TharionSettingsRow(
                        icon = Icons.Outlined.WorkspacePremium,
                        title = stringResource(R.string.profile_premium_title),
                        subtitle = stringResource(R.string.profile_premium_caption),
                        badgeLabel = stringResource(R.string.profile_premium_status),
                    )
                }

                Spacer(modifier = Modifier.height(22.dp))

                // Account group
                TharionSectionHeading(title = stringResource(R.string.profile_section_account))
                Spacer(modifier = Modifier.height(8.dp))
                TharionSurfaceCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = TharionPanelPrimary,
                    borderColor = TharionPanelBorder,
                    cornerRadius = 18.dp,
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        TharionSettingsRow(
                            icon = Icons.Outlined.AccountCircle,
                            title = stringResource(R.string.profile_account_details),
                            subtitle = if (showAccountDetails) "Tap to collapse" else email.ifEmpty { null },
                            onClick = { showAccountDetails = !showAccountDetails },
                            modifier = Modifier.testTag("profile_account_details_row"),
                        )
                        AnimatedVisibility(
                            visible = showAccountDetails,
                            enter = expandVertically() + fadeIn(),
                            exit = shrinkVertically() + fadeOut(),
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(TharionPanelSecondary)
                                    .padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                AccountDetailLine(
                                    label = stringResource(R.string.profile_account_email),
                                    value = email.ifEmpty { "—" },
                                )
                                AccountDetailLine(
                                    label = stringResource(R.string.profile_account_verification),
                                    value = if (isVerified) {
                                        stringResource(R.string.profile_status_verified)
                                    } else {
                                        stringResource(R.string.profile_status_unverified)
                                    },
                                )
                                AccountDetailLine(
                                    label = stringResource(R.string.profile_account_uid),
                                    value = currentUser?.uid?.take(12)?.plus("…") ?: "—",
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                // Workspace & Preferences group
                TharionSectionHeading(title = stringResource(R.string.profile_section_preferences))
                Spacer(modifier = Modifier.height(8.dp))
                TharionSurfaceCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = TharionPanelPrimary,
                    borderColor = TharionPanelBorder,
                    cornerRadius = 18.dp,
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        TharionSettingsRow(
                            icon = Icons.Outlined.Palette,
                            title = stringResource(R.string.profile_appearance),
                            subtitle = stringResource(R.string.profile_appearance_subtitle),
                            onClick = onOpenAppearance,
                            modifier = Modifier.testTag("profile_appearance_row"),
                        )
                        HorizontalDivider(
                            thickness = 0.75.dp,
                            color = TharionHairline,
                            modifier = Modifier.padding(horizontal = 16.dp),
                        )
                        TharionSettingsRow(
                            icon = Icons.Outlined.Shield,
                            title = stringResource(R.string.profile_privacy),
                            subtitle = stringResource(R.string.profile_privacy_subtitle),
                            onClick = onOpenPrivacy,
                            modifier = Modifier.testTag("profile_privacy_row"),
                        )
                    }
                }

                Spacer(modifier = Modifier.height(26.dp))

                // Sign Out action
                Surface(
                    onClick = { showSignOutDialog = true },
                    shape = RoundedCornerShape(14.dp),
                    color = TharionPanelPrimary,
                    border = BorderStroke(1.dp, TharionErrorBorder.copy(alpha = 0.55f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("profile_sign_out_button"),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Logout,
                            contentDescription = null,
                            tint = TharionError,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.action_sign_out),
                            style = TharionTypeTokens.MarketLabel.copy(fontWeight = FontWeight.SemiBold),
                            color = TharionError,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }

    if (showSignOutDialog) {
        AlertDialog(
            onDismissRequest = { showSignOutDialog = false },
            containerColor = TharionPanelSecondary,
            titleContentColor = TharionInkPrimary,
            textContentColor = TharionInkSecondary,
            title = {
                Text(
                    text = stringResource(R.string.profile_sign_out_title),
                    style = TharionTypeTokens.SectionHeading,
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.profile_sign_out_body),
                    style = TharionTypeTokens.BodySecondary,
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showSignOutDialog = false
                        onSignOutConfirmed()
                    },
                    modifier = Modifier.testTag("confirm_sign_out_button"),
                ) {
                    Text(
                        text = stringResource(R.string.profile_sign_out_confirm),
                        color = TharionError,
                        style = TharionTypeTokens.MarketLabel.copy(fontWeight = FontWeight.SemiBold),
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showSignOutDialog = false },
                    modifier = Modifier.testTag("cancel_sign_out_button"),
                ) {
                    Text(
                        text = stringResource(R.string.profile_sign_out_cancel),
                        color = TharionSilver,
                        style = TharionTypeTokens.MarketLabel,
                    )
                }
            },
        )
    }
}

@Composable
private fun AccountDetailLine(
    label: String,
    value: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = label,
            style = TharionTypeTokens.MetaCaption,
            color = TharionInkMuted,
        )
        Text(
            text = value,
            style = TharionTypeTokens.NumericValue,
            color = TharionInkPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(start = 16.dp),
        )
    }
}
