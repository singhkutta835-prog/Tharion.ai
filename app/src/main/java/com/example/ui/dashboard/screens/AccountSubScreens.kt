package com.example.ui.dashboard.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CloudSync
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.DesktopWindows
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Memory
import androidx.compose.material.icons.outlined.PhoneAndroid
import androidx.compose.material.icons.outlined.ShowChart
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.dashboard.components.TharionSectionHeading
import com.example.ui.dashboard.components.TharionSettingsRow
import com.example.ui.dashboard.components.TharionStatusPill
import com.example.ui.dashboard.components.TharionSubScreenHeader
import com.example.ui.dashboard.components.TharionSurfaceCard
import com.example.ui.theme.TharionBlack
import com.example.ui.theme.TharionHairline
import com.example.ui.theme.TharionInkMuted
import com.example.ui.theme.TharionInkPrimary
import com.example.ui.theme.TharionInkSecondary
import com.example.ui.theme.TharionPanelBorder
import com.example.ui.theme.TharionPanelElevated
import com.example.ui.theme.TharionPanelPrimary
import com.example.ui.theme.TharionPanelSecondary
import com.example.ui.theme.TharionSilverBright
import com.example.ui.theme.TharionSilverHairline
import com.example.ui.theme.TharionSpacing
import com.example.ui.theme.TharionTypeTokens

/**
 * Presentational Premium overview screen. Strictly NO prices, billing, or payment controls.
 */
@Composable
fun PremiumScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(TharionBlack)
            .navigationBarsPadding()
            .testTag("premium_screen"),
    ) {
        TharionSubScreenHeader(
            title = stringResource(R.string.premium_title),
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
                Spacer(modifier = Modifier.height(20.dp))

                TharionSurfaceCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = TharionPanelSecondary,
                    borderColor = TharionSilverHairline,
                    cornerRadius = 20.dp,
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(TharionPanelElevated)
                                    .border(0.75.dp, TharionSilverHairline, RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.WorkspacePremium,
                                    contentDescription = null,
                                    tint = TharionSilverBright,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                            TharionStatusPill(label = stringResource(R.string.premium_badge))
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = stringResource(R.string.premium_headline),
                            style = TharionTypeTokens.ScreenHeading,
                            color = TharionInkPrimary,
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.premium_body),
                            style = TharionTypeTokens.BodySecondary,
                            color = TharionInkSecondary,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                TharionSectionHeading(title = stringResource(R.string.premium_planned_label))
                Spacer(modifier = Modifier.height(8.dp))
                TharionSurfaceCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = TharionPanelPrimary,
                    borderColor = TharionPanelBorder,
                    cornerRadius = 18.dp,
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        TharionSettingsRow(
                            icon = Icons.Outlined.ShowChart,
                            title = stringResource(R.string.premium_item_1_title),
                            subtitle = stringResource(R.string.premium_item_1_sub),
                            badgeLabel = "Planned",
                            showChevron = false,
                        )
                        HorizontalDivider(
                            thickness = 0.75.dp,
                            color = TharionHairline,
                            modifier = Modifier.padding(horizontal = 16.dp),
                        )
                        TharionSettingsRow(
                            icon = Icons.Outlined.Insights,
                            title = stringResource(R.string.premium_item_2_title),
                            subtitle = stringResource(R.string.premium_item_2_sub),
                            badgeLabel = "Planned",
                            showChevron = false,
                        )
                        HorizontalDivider(
                            thickness = 0.75.dp,
                            color = TharionHairline,
                            modifier = Modifier.padding(horizontal = 16.dp),
                        )
                        TharionSettingsRow(
                            icon = Icons.Outlined.CloudSync,
                            title = stringResource(R.string.premium_item_3_title),
                            subtitle = stringResource(R.string.premium_item_3_sub),
                            badgeLabel = "Planned",
                            showChevron = false,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = stringResource(R.string.premium_footer_note),
                    style = TharionTypeTokens.MetaCaption,
                    color = TharionInkMuted,
                )
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

/**
 * Informational Appearance screen documenting Obsidian Dark and reserving PC Mode for a future phase.
 */
@Composable
fun AppearanceScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(TharionBlack)
            .navigationBarsPadding()
            .testTag("appearance_screen"),
    ) {
        TharionSubScreenHeader(
            title = stringResource(R.string.appearance_title),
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
                Spacer(modifier = Modifier.height(20.dp))

                TharionSectionHeading(title = stringResource(R.string.appearance_active_label))
                Spacer(modifier = Modifier.height(8.dp))
                TharionSurfaceCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = TharionPanelPrimary,
                    borderColor = TharionSilverHairline,
                    cornerRadius = 18.dp,
                ) {
                    TharionSettingsRow(
                        icon = Icons.Outlined.DarkMode,
                        title = stringResource(R.string.appearance_dark_name),
                        subtitle = stringResource(R.string.appearance_dark_desc),
                        badgeLabel = "Active",
                        showChevron = false,
                    )
                }

                Spacer(modifier = Modifier.height(22.dp))

                TharionSectionHeading(title = stringResource(R.string.appearance_display_label))
                Spacer(modifier = Modifier.height(8.dp))
                TharionSurfaceCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = TharionPanelPrimary,
                    borderColor = TharionPanelBorder,
                    cornerRadius = 18.dp,
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        TharionSettingsRow(
                            icon = Icons.Outlined.PhoneAndroid,
                            title = stringResource(R.string.appearance_mobile_name),
                            badgeLabel = stringResource(R.string.appearance_mobile_status),
                            showChevron = false,
                        )
                        HorizontalDivider(
                            thickness = 0.75.dp,
                            color = TharionHairline,
                            modifier = Modifier.padding(horizontal = 16.dp),
                        )
                        TharionSettingsRow(
                            icon = Icons.Outlined.DesktopWindows,
                            title = stringResource(R.string.appearance_pc_name),
                            subtitle = stringResource(R.string.appearance_pc_desc),
                            badgeLabel = stringResource(R.string.appearance_pc_status),
                            showChevron = false,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

/**
 * Informational Privacy & Security summary reflecting the active authentication configuration.
 */
@Composable
fun PrivacyScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(TharionBlack)
            .navigationBarsPadding()
            .testTag("privacy_screen"),
    ) {
        TharionSubScreenHeader(
            title = stringResource(R.string.privacy_title),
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
                Spacer(modifier = Modifier.height(20.dp))

                TharionSectionHeading(title = stringResource(R.string.privacy_auth_label))
                Spacer(modifier = Modifier.height(8.dp))
                TharionSurfaceCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = TharionPanelPrimary,
                    borderColor = TharionPanelBorder,
                    cornerRadius = 18.dp,
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        TharionSettingsRow(
                            icon = Icons.Outlined.Lock,
                            title = stringResource(R.string.privacy_item_firebase_title),
                            subtitle = stringResource(R.string.privacy_item_firebase_desc),
                            showChevron = false,
                        )
                        HorizontalDivider(
                            thickness = 0.75.dp,
                            color = TharionHairline,
                            modifier = Modifier.padding(horizontal = 16.dp),
                        )
                        TharionSettingsRow(
                            icon = Icons.Outlined.VerifiedUser,
                            title = stringResource(R.string.privacy_item_verify_title),
                            subtitle = stringResource(R.string.privacy_item_verify_desc),
                            showChevron = false,
                        )
                        HorizontalDivider(
                            thickness = 0.75.dp,
                            color = TharionHairline,
                            modifier = Modifier.padding(horizontal = 16.dp),
                        )
                        TharionSettingsRow(
                            icon = Icons.Outlined.VisibilityOff,
                            title = stringResource(R.string.privacy_item_storage_title),
                            subtitle = stringResource(R.string.privacy_item_storage_desc),
                            showChevron = false,
                        )
                        HorizontalDivider(
                            thickness = 0.75.dp,
                            color = TharionHairline,
                            modifier = Modifier.padding(horizontal = 16.dp),
                        )
                        TharionSettingsRow(
                            icon = Icons.Outlined.Memory,
                            title = stringResource(R.string.privacy_item_telemetry_title),
                            subtitle = stringResource(R.string.privacy_item_telemetry_desc),
                            showChevron = false,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}
