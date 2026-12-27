package com.example.ui.dashboard.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.dashboard.MarketCategory
import com.example.dashboard.MarketRegion
import com.example.dashboard.MarketStatusSlot
import com.example.ui.components.TharionLogoMark
import com.example.ui.motion.MotionTokens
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
import com.example.ui.theme.TharionTypeTokens

/**
 * Primary segmented control for Stocks / Crypto / Forex with smooth sliding platinum indicator.
 */
@Composable
fun MarketCategorySelector(
    selectedCategory: MarketCategory,
    onCategorySelected: (MarketCategory) -> Unit,
    modifier: Modifier = Modifier,
) {
    val categories = MarketCategory.entries
    val selectedIndex = categories.indexOf(selectedCategory).coerceAtLeast(0)

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(TharionPanelPrimary)
            .border(1.dp, TharionPanelBorder, RoundedCornerShape(14.dp))
            .padding(4.dp)
            .testTag("market_category_selector"),
    ) {
        val segmentWidth = maxWidth / categories.size
        val indicatorOffset by animateDpAsState(
            targetValue = segmentWidth * selectedIndex,
            animationSpec = tween(
                durationMillis = 260,
                easing = MotionTokens.EaseOutQuint,
            ),
            label = "category_indicator_offset",
        )

        Box(
            modifier = Modifier
                .offset(x = indicatorOffset)
                .width(segmentWidth)
                .fillMaxHeight()
                .clip(RoundedCornerShape(10.dp))
                .background(TharionPanelElevated)
                .border(0.75.dp, TharionSilverHairline, RoundedCornerShape(10.dp)),
        )

        Row(modifier = Modifier.fillMaxWidth()) {
            categories.forEach { category ->
                val isSelected = category == selectedCategory
                val textColor by animateColorAsState(
                    targetValue = if (isSelected) TharionSilverBright else TharionInkSecondary,
                    animationSpec = tween(180, easing = MotionTokens.EaseInOutRefined),
                    label = "category_text_${category.name}",
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { onCategorySelected(category) }
                        .testTag("category_tab_${category.name.lowercase()}"),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = category.label,
                        style = TharionTypeTokens.MarketLabel.copy(
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        ),
                        color = textColor,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

/**
 * Compact region filter pills for India / US / Global.
 * Reserves full 48.dp touch targets vertically via Surface sizing / padding.
 */
@Composable
fun MarketRegionSelector(
    selectedRegion: MarketRegion,
    onRegionSelected: (MarketRegion) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .testTag("market_region_selector"),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        MarketRegion.entries.forEach { region ->
            val isSelected = region == selectedRegion
            val bgColor by animateColorAsState(
                targetValue = if (isSelected) TharionSilverSoft else Color.Transparent,
                animationSpec = tween(180, easing = MotionTokens.EaseInOutRefined),
                label = "region_bg_${region.name}",
            )
            val borderColor by animateColorAsState(
                targetValue = if (isSelected) TharionSilverHairline else TharionPanelBorder,
                animationSpec = tween(180, easing = MotionTokens.EaseInOutRefined),
                label = "region_border_${region.name}",
            )
            val textColor by animateColorAsState(
                targetValue = if (isSelected) TharionSilverBright else TharionInkSecondary,
                animationSpec = tween(180, easing = MotionTokens.EaseInOutRefined),
                label = "region_text_${region.name}",
            )

            Box(
                modifier = Modifier
                    .height(48.dp)
                    .clickable { onRegionSelected(region) }
                    .testTag("region_pill_${region.name.lowercase()}"),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .height(34.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(bgColor)
                        .border(0.85.dp, borderColor, RoundedCornerShape(999.dp))
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = region.label,
                        style = TharionTypeTokens.MetaCaption.copy(
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        ),
                        color = textColor,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

/**
 * Exact 2-card Market Status section presenting strictly honest neutral states.
 */
@Composable
fun MarketStatusSection(
    statusSlots: List<MarketStatusSlot>,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        TharionSectionHeading(title = stringResource(R.string.section_market_status))
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            statusSlots.take(2).forEachIndexed { index, slot ->
                TharionSurfaceCard(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("market_status_card_$index"),
                    containerColor = TharionPanelPrimary,
                    borderColor = TharionPanelBorder,
                    cornerRadius = 16.dp,
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Icon(
                                imageVector = if (index == 0) Icons.Outlined.Schedule else Icons.Outlined.CloudOff,
                                contentDescription = null,
                                tint = TharionInkMuted,
                                modifier = Modifier.size(16.dp),
                            )
                            TharionStatusPill(label = slot.statusBadge)
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = slot.title,
                            style = TharionTypeTokens.MetaCaption,
                            color = TharionInkMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = slot.primaryText,
                            style = TharionTypeTokens.MarketLabel,
                            color = TharionInkPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = slot.secondaryText,
                            style = TharionTypeTokens.MetaCaption,
                            color = TharionInkSecondary,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
    }
}

/**
 * Elevated focal entry card leading to the Analysis Market Selector & Workspace.
 * Uses the authentic TharionLogoMark with calm platinum styling (zero fake signals or yellow).
 */
@Composable
fun TharionAnalysisEntryCard(
    onOpenAnalysis: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onOpenAnalysis,
        shape = RoundedCornerShape(20.dp),
        color = TharionPanelSecondary,
        border = BorderStroke(1.dp, TharionSilverHairline),
        modifier = modifier
            .fillMaxWidth()
            .testTag("tharion_analysis_entry_card"),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Subtle machined platinum specular hairline along the top edge
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(
                        Brush.horizontalGradient(
                            colorStops = arrayOf(
                                0.0f to Color.Transparent,
                                0.25f to TharionSilver.copy(alpha = 0.28f),
                                0.5f to TharionSilverBright.copy(alpha = 0.45f),
                                0.75f to TharionSilver.copy(alpha = 0.28f),
                                1.0f to Color.Transparent,
                            ),
                        ),
                    ),
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 18.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TharionLogoMark(size = 44.dp, showDepthElevation = true)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.analysis_entry_overline),
                            style = TharionTypeTokens.SectionOverline,
                            color = TharionInkMuted,
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = stringResource(R.string.analysis_entry_title),
                            style = TharionTypeTokens.AnalysisHeading,
                            color = TharionInkPrimary,
                            maxLines = 1,
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = stringResource(R.string.analysis_entry_subtitle),
                    style = TharionTypeTokens.BodySecondary,
                    color = TharionInkSecondary,
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = stringResource(R.string.analysis_entry_cta),
                        style = TharionTypeTokens.MarketLabel.copy(fontWeight = FontWeight.SemiBold),
                        color = TharionSilverBright,
                    )
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(TharionPanelElevated)
                            .border(0.75.dp, TharionSilverHairline, RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = stringResource(R.string.cd_open_analysis),
                            tint = TharionSilverBright,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }
            }
        }
    }
}

/**
 * Institutional Market Movers structural table displaying strictly neutral placeholder rows.
 */
@Composable
fun MarketMoversSection(
    category: MarketCategory,
    region: MarketRegion,
    onBrowseClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        TharionSectionHeading(
            title = "${stringResource(R.string.section_market_movers)} · ${region.label.uppercase()} ${category.label.uppercase()}",
            trailingActionLabel = stringResource(R.string.market_movers_browse),
            trailingTestTag = "market_movers_browse_button",
            onTrailingClick = onBrowseClick,
        )
        Spacer(modifier = Modifier.height(6.dp))
        TharionSurfaceCard(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("market_movers_card"),
            containerColor = TharionPanelPrimary,
            borderColor = TharionPanelBorder,
            cornerRadius = 16.dp,
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(TharionPanelSecondary)
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.market_movers_col_instrument),
                        style = TharionTypeTokens.SectionOverline,
                        color = TharionInkMuted,
                        modifier = Modifier.weight(1.8f),
                    )
                    Text(
                        text = stringResource(R.string.market_movers_col_last),
                        style = TharionTypeTokens.SectionOverline,
                        color = TharionInkMuted,
                        textAlign = TextAlign.End,
                        modifier = Modifier.weight(0.9f),
                    )
                    Text(
                        text = stringResource(R.string.market_movers_col_change),
                        style = TharionTypeTokens.SectionOverline,
                        color = TharionInkMuted,
                        textAlign = TextAlign.End,
                        modifier = Modifier.weight(0.8f),
                    )
                }
                HorizontalDivider(thickness = 0.75.dp, color = TharionHairline)

                repeat(3) { index ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1.8f)) {
                            Text(
                                text = "—",
                                style = TharionTypeTokens.NumericValue,
                                color = TharionInkSecondary,
                            )
                            Text(
                                text = stringResource(R.string.market_movers_row_empty),
                                style = TharionTypeTokens.MetaCaption,
                                color = TharionInkMuted,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        Text(
                            text = "—",
                            style = TharionTypeTokens.NumericValue,
                            color = TharionInkMuted,
                            textAlign = TextAlign.End,
                            modifier = Modifier.weight(0.9f),
                        )
                        Text(
                            text = "—",
                            style = TharionTypeTokens.NumericValue,
                            color = TharionInkMuted,
                            textAlign = TextAlign.End,
                            modifier = Modifier.weight(0.8f),
                        )
                    }
                    if (index < 2) {
                        HorizontalDivider(thickness = 0.75.dp, color = TharionHairline)
                    }
                }

                HorizontalDivider(thickness = 0.75.dp, color = TharionHairline)
                Text(
                    text = stringResource(R.string.market_movers_footer),
                    style = TharionTypeTokens.MetaCaption,
                    color = TharionInkMuted,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                )
            }
        }
    }
}
