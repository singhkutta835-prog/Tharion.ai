package com.example.ui.dashboard.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Article
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.dashboard.DiscoverFilter
import com.example.ui.dashboard.components.TharionEmptyStateCard
import com.example.ui.motion.MotionTokens
import com.example.ui.theme.TharionInkPrimary
import com.example.ui.theme.TharionInkSecondary
import com.example.ui.theme.TharionPanelBorder
import com.example.ui.theme.TharionSilverBright
import com.example.ui.theme.TharionSilverHairline
import com.example.ui.theme.TharionSilverSoft
import com.example.ui.theme.TharionSpacing
import com.example.ui.theme.TharionTypeTokens

/**
 * Discover tab with presentational category filter pills and honest empty news area.
 * Zero fabricated headlines, timestamps, or editorial articles.
 */
@Composable
fun DiscoverScreen(
    selectedFilter: DiscoverFilter,
    scrollState: ScrollState,
    onFilterSelected: (DiscoverFilter) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .testTag("discover_screen"),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp)
                .padding(horizontal = TharionSpacing.ScreenHorizontal),
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = stringResource(R.string.discover_title),
                style = TharionTypeTokens.ScreenHeading,
                color = TharionInkPrimary,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = stringResource(R.string.discover_subtitle),
                style = TharionTypeTokens.BodySecondary,
                color = TharionInkSecondary,
            )
            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                DiscoverFilter.entries.forEach { filter ->
                    val isSelected = filter == selectedFilter
                    val bgColor by animateColorAsState(
                        targetValue = if (isSelected) TharionSilverSoft else Color.Transparent,
                        animationSpec = tween(180, easing = MotionTokens.EaseInOutRefined),
                        label = "discover_bg_${filter.name}",
                    )
                    val borderColor by animateColorAsState(
                        targetValue = if (isSelected) TharionSilverHairline else TharionPanelBorder,
                        animationSpec = tween(180, easing = MotionTokens.EaseInOutRefined),
                        label = "discover_border_${filter.name}",
                    )
                    val textColor by animateColorAsState(
                        targetValue = if (isSelected) TharionSilverBright else TharionInkSecondary,
                        animationSpec = tween(180, easing = MotionTokens.EaseInOutRefined),
                        label = "discover_text_${filter.name}",
                    )

                    Box(
                        modifier = Modifier
                            .height(48.dp)
                            .clickable { onFilterSelected(filter) }
                            .testTag("discover_filter_${filter.name.lowercase()}"),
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
                                text = filter.label,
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

            Spacer(modifier = Modifier.height(14.dp))

            TharionEmptyStateCard(
                icon = Icons.Outlined.Article,
                title = stringResource(R.string.discover_empty_title),
                body = "${stringResource(R.string.discover_filter_empty, selectedFilter.label)}\n\n${stringResource(R.string.discover_empty_body)}",
            )

            Spacer(modifier = Modifier.height(28.dp))
        }
    }
}
