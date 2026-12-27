package com.example.ui.dashboard.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShowChart
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.ShowChart
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.dashboard.DashboardTab
import com.example.ui.motion.MotionTokens
import com.example.ui.theme.TharionAiSignatureBorder
import com.example.ui.theme.TharionAiSignatureTint
import com.example.ui.theme.TharionAiSignatureYellow
import com.example.ui.theme.TharionBlack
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
import com.example.ui.theme.TharionSilverSoft
import com.example.ui.theme.TharionSpacing
import com.example.ui.theme.TharionTypeTokens

/**
 * Primary dashboard header: left brand wordmark THARION.AI, right Search,
 * Notifications, and Profile actions. Zero "Market" label and zero green LIVE pill.
 */
@Composable
fun TharionTopHeader(
    userInitial: String?,
    onSearchClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(TharionBlack)
            .statusBarsPadding(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(TharionSpacing.HeaderHeight)
                .padding(start = TharionSpacing.ScreenHorizontal, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.brand_name),
                style = TharionTypeTokens.DashboardBrandWordmark,
                color = TharionInkPrimary,
                maxLines = 1,
                modifier = Modifier
                    .weight(1f)
                    .testTag("dashboard_brand_wordmark"),
            )

            IconButton(
                onClick = onSearchClick,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("header_search_button"),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Search,
                    contentDescription = stringResource(R.string.cd_search),
                    tint = TharionInkSecondary,
                    modifier = Modifier.size(22.dp),
                )
            }

            IconButton(
                onClick = onNotificationsClick,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("header_notifications_button"),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Notifications,
                    contentDescription = stringResource(R.string.cd_notifications),
                    tint = TharionInkSecondary,
                    modifier = Modifier.size(22.dp),
                )
            }

            IconButton(
                onClick = onProfileClick,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("header_profile_button"),
            ) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(TharionPanelSecondary)
                        .border(1.dp, TharionPanelBorder, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    if (!userInitial.isNullOrBlank()) {
                        Text(
                            text = userInitial.take(1).uppercase(),
                            style = TharionTypeTokens.StatusBadge.copy(fontWeight = FontWeight.SemiBold),
                            color = TharionSilverBright,
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Outlined.Person,
                            contentDescription = stringResource(R.string.cd_profile),
                            tint = TharionSilver,
                            modifier = Modifier.size(17.dp),
                        )
                    }
                }
            }
        }
        HorizontalDivider(thickness = 0.75.dp, color = TharionHairline)
    }
}

/**
 * Clean secondary screen header with back navigation, title, and optional trailing control.
 */
@Composable
fun TharionSubScreenHeader(
    title: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    trailingContent: @Composable RowScope.() -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(TharionBlack)
            .statusBarsPadding(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(TharionSpacing.HeaderHeight)
                .padding(horizontal = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("subscreen_back_button"),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.cd_back),
                    tint = TharionInkPrimary,
                    modifier = Modifier.size(22.dp),
                )
            }
            Text(
                text = title,
                style = TharionTypeTokens.SectionHeading,
                color = TharionInkPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 4.dp),
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                content = trailingContent,
            )
        }
        HorizontalDivider(thickness = 0.75.dp, color = TharionHairline)
    }
}

/**
 * Exact 4-item persistent bottom navigation bar.
 * Signature yellow is intentionally scoped ONLY to the Tharion AI destination icon.
 */
@Composable
fun TharionBottomBar(
    selectedTab: DashboardTab,
    onTabSelected: (DashboardTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(TharionBlack)
            .navigationBarsPadding(),
    ) {
        HorizontalDivider(thickness = 0.75.dp, color = TharionHairline)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(TharionSpacing.BottomBarHeight)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            DashboardTab.entries.forEach { tab ->
                val isSelected = tab == selectedTab
                val isAiTab = tab == DashboardTab.THARION_AI
                val label = when (tab) {
                    DashboardTab.MARKET -> stringResource(R.string.nav_market)
                    DashboardTab.WATCHLIST -> stringResource(R.string.nav_watchlist)
                    DashboardTab.THARION_AI -> stringResource(R.string.nav_tharion_ai)
                    DashboardTab.DISCOVER -> stringResource(R.string.nav_discover)
                }
                val iconVector = when (tab) {
                    DashboardTab.MARKET -> if (isSelected) Icons.Rounded.ShowChart else Icons.Outlined.ShowChart
                    DashboardTab.WATCHLIST -> if (isSelected) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder
                    DashboardTab.THARION_AI -> if (isSelected) Icons.Rounded.AutoAwesome else Icons.Outlined.AutoAwesome
                    DashboardTab.DISCOVER -> if (isSelected) Icons.Rounded.Explore else Icons.Outlined.Explore
                }
                val iconTint by animateColorAsState(
                    targetValue = when {
                        isAiTab && isSelected -> TharionAiSignatureYellow
                        isAiTab -> TharionAiSignatureYellow.copy(alpha = 0.72f)
                        isSelected -> TharionSilverBright
                        else -> TharionInkMuted
                    },
                    animationSpec = tween(200, easing = MotionTokens.EaseInOutRefined),
                    label = "nav_icon_tint_${tab.name}",
                )
                val labelTint by animateColorAsState(
                    targetValue = if (isSelected) TharionInkPrimary else TharionInkMuted,
                    animationSpec = tween(200, easing = MotionTokens.EaseInOutRefined),
                    label = "nav_label_tint_${tab.name}",
                )
                val indicatorAlpha by animateFloatAsState(
                    targetValue = if (isSelected) 1f else 0f,
                    animationSpec = tween(220, easing = MotionTokens.EaseOutQuint),
                    label = "nav_indicator_alpha_${tab.name}",
                )
                val indicatorColor = if (isAiTab) TharionAiSignatureYellow else TharionSilverBright

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onTabSelected(tab) }
                        .testTag("bottom_nav_${tab.name.lowercase()}"),
                    contentAlignment = Alignment.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .width(24.dp)
                            .height(2.dp)
                            .alpha(indicatorAlpha)
                            .clip(RoundedCornerShape(bottomStart = 2.dp, bottomEnd = 2.dp))
                            .background(indicatorColor),
                    )
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = iconVector,
                            contentDescription = label,
                            tint = iconTint,
                            modifier = Modifier.size(22.dp),
                        )
                        Text(
                            text = label,
                            style = TharionTypeTokens.NavLabel,
                            color = labelTint,
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TharionSurfaceCard(
    modifier: Modifier = Modifier,
    containerColor: Color = TharionPanelPrimary,
    borderColor: Color = TharionPanelBorder,
    cornerRadius: Dp = 18.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    val shape = RoundedCornerShape(cornerRadius)
    if (onClick != null) {
        Surface(
            onClick = onClick,
            shape = shape,
            color = containerColor,
            border = BorderStroke(1.dp, borderColor),
            modifier = modifier,
        ) {
            content()
        }
    } else {
        Surface(
            shape = shape,
            color = containerColor,
            border = BorderStroke(1.dp, borderColor),
            modifier = modifier,
        ) {
            content()
        }
    }
}

@Composable
fun TharionSectionHeading(
    title: String,
    modifier: Modifier = Modifier,
    trailingActionLabel: String? = null,
    trailingTestTag: String? = null,
    onTrailingClick: (() -> Unit)? = null,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            style = TharionTypeTokens.SectionOverline,
            color = TharionInkMuted,
            modifier = Modifier.weight(1f),
        )
        if (trailingActionLabel != null && onTrailingClick != null) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onTrailingClick)
                    .padding(horizontal = 6.dp, vertical = 12.dp)
                    .let { base ->
                        if (trailingTestTag != null) base.testTag(trailingTestTag) else base
                    },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = trailingActionLabel,
                    style = TharionTypeTokens.MetaCaption.copy(fontWeight = FontWeight.Medium),
                    color = TharionSilver,
                )
                Spacer(modifier = Modifier.width(2.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                    contentDescription = null,
                    tint = TharionSilver,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}

@Composable
fun TharionStatusPill(
    label: String,
    modifier: Modifier = Modifier,
    isSignatureYellow: Boolean = false,
    isPlatinumHighlight: Boolean = false,
) {
    val bg = when {
        isSignatureYellow -> TharionAiSignatureTint
        isPlatinumHighlight -> TharionSilverSoft
        else -> TharionPanelElevated
    }
    val border = when {
        isSignatureYellow -> TharionAiSignatureBorder
        isPlatinumHighlight -> TharionSilverHairline
        else -> TharionPanelBorder
    }
    val textColor = when {
        isSignatureYellow -> TharionAiSignatureYellow
        isPlatinumHighlight -> TharionSilverBright
        else -> TharionInkSecondary
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(999.dp))
            .background(bg)
            .border(0.75.dp, border, RoundedCornerShape(999.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = TharionTypeTokens.StatusBadge,
            color = textColor,
            maxLines = 1,
        )
    }
}

@Composable
fun TharionEmptyStateCard(
    icon: ImageVector,
    title: String,
    body: String,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    actionTestTag: String? = null,
    onActionClick: (() -> Unit)? = null,
) {
    TharionSurfaceCard(
        modifier = modifier.fillMaxWidth(),
        containerColor = TharionPanelPrimary,
        borderColor = TharionPanelBorder,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(TharionPanelSecondary)
                    .border(1.dp, TharionPanelBorder, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = TharionSilver,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = title,
                style = TharionTypeTokens.SectionHeading,
                color = TharionInkPrimary,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = body,
                style = TharionTypeTokens.BodySecondary,
                color = TharionInkSecondary,
                textAlign = TextAlign.Center,
            )
            if (actionLabel != null && onActionClick != null) {
                Spacer(modifier = Modifier.height(20.dp))
                Surface(
                    onClick = onActionClick,
                    shape = RoundedCornerShape(999.dp),
                    color = TharionPanelElevated,
                    border = BorderStroke(1.dp, TharionSilverHairline),
                    modifier = Modifier
                        .height(48.dp)
                        .let { base ->
                            if (actionTestTag != null) base.testTag(actionTestTag) else base
                        },
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = actionLabel,
                            style = TharionTypeTokens.MarketLabel,
                            color = TharionSilverBright,
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TharionSettingsRow(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    badgeLabel: String? = null,
    showChevron: Boolean = true,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val rowContent: @Composable () -> Unit = {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(TharionPanelSecondary)
                    .border(0.75.dp, TharionHairline, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = TharionSilver,
                    modifier = Modifier.size(18.dp),
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = TharionTypeTokens.MarketLabel,
                    color = TharionInkPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (!subtitle.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        style = TharionTypeTokens.MetaCaption,
                        color = TharionInkSecondary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            if (!badgeLabel.isNullOrBlank()) {
                Spacer(modifier = Modifier.width(8.dp))
                TharionStatusPill(label = badgeLabel)
            }
            if (showChevron) {
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                    contentDescription = null,
                    tint = TharionInkMuted,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
    }

    if (onClick != null) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .clickable(onClick = onClick),
        ) {
            rowContent()
        }
    } else {
        Box(modifier = modifier.fillMaxWidth()) {
            rowContent()
        }
    }
}
