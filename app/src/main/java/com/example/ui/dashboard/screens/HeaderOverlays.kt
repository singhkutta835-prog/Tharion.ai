package com.example.ui.dashboard.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.dashboard.MarketCategory
import com.example.ui.dashboard.components.TharionEmptyStateCard
import com.example.ui.dashboard.components.TharionSubScreenHeader
import com.example.ui.motion.MotionTokens
import com.example.ui.theme.TharionBlack
import com.example.ui.theme.TharionInkMuted
import com.example.ui.theme.TharionInkPrimary
import com.example.ui.theme.TharionInkSecondary
import com.example.ui.theme.TharionPanelBorder
import com.example.ui.theme.TharionPanelElevated
import com.example.ui.theme.TharionPanelPrimary
import com.example.ui.theme.TharionSilver
import com.example.ui.theme.TharionSilverBright
import com.example.ui.theme.TharionSilverHairline
import com.example.ui.theme.TharionSilverSoft
import com.example.ui.theme.TharionSpacing
import com.example.ui.theme.TharionTypeTokens

/**
 * Full-screen Search overlay. Zero fabricated symbol catalogue or results.
 * Users can type any symbol and jump straight into the empty Analysis Workspace shell.
 */
@Composable
fun SearchScreen(
    query: String,
    selectedCategory: MarketCategory?,
    onQueryChanged: (String) -> Unit,
    onCategoryChanged: (MarketCategory?) -> Unit,
    onOpenSymbolInWorkspace: (String, MarketCategory) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val trimmedQuery = query.trim()
    val effectiveCategory = selectedCategory ?: MarketCategory.STOCKS

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(TharionBlack)
            .navigationBarsPadding()
            .imePadding()
            .testTag("search_screen"),
    ) {
        TharionSubScreenHeader(
            title = stringResource(R.string.search_title),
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
                Spacer(modifier = Modifier.height(16.dp))

                // Institutional search input bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(TharionPanelPrimary)
                        .border(1.dp, TharionPanelBorder, RoundedCornerShape(14.dp))
                        .padding(start = 14.dp, end = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = null,
                        tint = TharionInkMuted,
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.CenterStart,
                    ) {
                        if (query.isEmpty()) {
                            Text(
                                text = stringResource(R.string.search_placeholder),
                                style = TharionTypeTokens.BodySecondary,
                                color = TharionInkMuted,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        BasicTextField(
                            value = query,
                            onValueChange = onQueryChanged,
                            singleLine = true,
                            textStyle = TharionTypeTokens.MarketLabel.copy(color = TharionInkPrimary),
                            cursorBrush = SolidColor(TharionSilverBright),
                            keyboardOptions = KeyboardOptions(
                                capitalization = KeyboardCapitalization.Characters,
                                imeAction = ImeAction.Search,
                            ),
                            keyboardActions = KeyboardActions(
                                onSearch = {
                                    if (trimmedQuery.isNotEmpty()) {
                                        onOpenSymbolInWorkspace(trimmedQuery, effectiveCategory)
                                    }
                                },
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("search_input_field"),
                        )
                    }
                    if (query.isNotEmpty()) {
                        IconButton(
                            onClick = { onQueryChanged("") },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("search_clear_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = stringResource(R.string.cd_clear_search),
                                tint = TharionInkSecondary,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    SearchFilterChip(
                        label = stringResource(R.string.search_all_categories),
                        isSelected = selectedCategory == null,
                        tag = "search_filter_all",
                        onClick = { onCategoryChanged(null) },
                    )
                    MarketCategory.entries.forEach { category ->
                        SearchFilterChip(
                            label = category.label,
                            isSelected = selectedCategory == category,
                            tag = "search_filter_${category.name.lowercase()}",
                            onClick = { onCategoryChanged(category) },
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (trimmedQuery.isNotEmpty()) {
                    Surface(
                        onClick = { onOpenSymbolInWorkspace(trimmedQuery, effectiveCategory) },
                        shape = RoundedCornerShape(16.dp),
                        color = TharionPanelElevated,
                        border = BorderStroke(1.dp, TharionSilverHairline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("search_open_workspace_button"),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stringResource(
                                        R.string.search_open_workspace_cta,
                                        trimmedQuery.uppercase(),
                                    ),
                                    style = TharionTypeTokens.MarketLabel.copy(fontWeight = FontWeight.SemiBold),
                                    color = TharionSilverBright,
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = stringResource(
                                        R.string.search_category_caption,
                                        effectiveCategory.label,
                                    ),
                                    style = TharionTypeTokens.MetaCaption,
                                    color = TharionInkSecondary,
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = TharionSilverBright,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                TharionEmptyStateCard(
                    icon = Icons.Outlined.SearchOff,
                    title = stringResource(R.string.search_empty_title),
                    body = stringResource(R.string.search_empty_body),
                )

                Spacer(modifier = Modifier.height(28.dp))
            }
        }
    }
}

@Composable
private fun SearchFilterChip(
    label: String,
    isSelected: Boolean,
    tag: String,
    onClick: () -> Unit,
) {
    val bgColor by animateColorAsState(
        targetValue = if (isSelected) TharionSilverSoft else Color.Transparent,
        animationSpec = tween(180, easing = MotionTokens.EaseInOutRefined),
        label = "search_chip_bg_$label",
    )
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) TharionSilverHairline else TharionPanelBorder,
        animationSpec = tween(180, easing = MotionTokens.EaseInOutRefined),
        label = "search_chip_border_$label",
    )
    val textColor by animateColorAsState(
        targetValue = if (isSelected) TharionSilverBright else TharionInkSecondary,
        animationSpec = tween(180, easing = MotionTokens.EaseInOutRefined),
        label = "search_chip_text_$label",
    )

    Box(
        modifier = Modifier
            .height(48.dp)
            .clickable(onClick = onClick)
            .testTag(tag),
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
                text = label,
                style = TharionTypeTokens.MetaCaption.copy(
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                ),
                color = textColor,
                maxLines = 1,
            )
        }
    }
}

/**
 * Clean empty Notifications overlay. Zero fabricated alerts or timestamps.
 */
@Composable
fun NotificationsScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(TharionBlack)
            .navigationBarsPadding()
            .testTag("notifications_screen"),
    ) {
        TharionSubScreenHeader(
            title = stringResource(R.string.notifications_title),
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
                Spacer(modifier = Modifier.height(24.dp))
                TharionEmptyStateCard(
                    icon = Icons.Outlined.NotificationsNone,
                    title = stringResource(R.string.notifications_empty_title),
                    body = stringResource(R.string.notifications_empty_body),
                )
                Spacer(modifier = Modifier.height(28.dp))
            }
        }
    }
}
