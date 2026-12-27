package com.example.ui.dashboard.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.material.icons.outlined.CandlestickChart
import androidx.compose.material.icons.outlined.CompareArrows
import androidx.compose.material.icons.outlined.Create
import androidx.compose.material.icons.outlined.CurrencyBitcoin
import androidx.compose.material.icons.outlined.CurrencyExchange
import androidx.compose.material.icons.outlined.FilterCenterFocus
import androidx.compose.material.icons.outlined.Functions
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.ShowChart
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.dashboard.AnalysisPreviewState
import com.example.dashboard.AnalysisTimeframe
import com.example.dashboard.MarketCategory
import com.example.dashboard.MarketRegion
import com.example.ui.components.TharionLogoMark
import com.example.ui.dashboard.components.MarketCategorySelector
import com.example.ui.dashboard.components.MarketRegionSelector
import com.example.ui.dashboard.components.TharionSectionHeading
import com.example.ui.dashboard.components.TharionSettingsRow
import com.example.ui.dashboard.components.TharionStatusPill
import com.example.ui.dashboard.components.TharionSubScreenHeader
import com.example.ui.dashboard.components.TharionSurfaceCard
import com.example.ui.motion.MotionTokens
import com.example.ui.motion.rememberPrefersReducedMotion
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
import kotlinx.coroutines.delay

/**
 * Analysis Market Selection screen launched from the THARION ANALYSIS dashboard card.
 * Allows selecting category, region, or typing a custom symbol to enter the empty Analysis Workspace.
 */
@Composable
fun AnalysisMarketSelectScreen(
    symbolQuery: String,
    selectedCategory: MarketCategory,
    selectedRegion: MarketRegion,
    onSymbolQueryChanged: (String) -> Unit,
    onCategorySelected: (MarketCategory) -> Unit,
    onRegionSelected: (MarketRegion) -> Unit,
    onOpenWorkspace: (symbol: String, category: MarketCategory, region: MarketRegion) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(TharionBlack)
            .navigationBarsPadding()
            .imePadding()
            .testTag("analysis_market_select_screen"),
    ) {
        TharionSubScreenHeader(
            title = stringResource(R.string.analysis_select_title),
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
                Text(
                    text = stringResource(R.string.analysis_select_subtitle),
                    style = TharionTypeTokens.BodySecondary,
                    color = TharionInkSecondary,
                )

                Spacer(modifier = Modifier.height(18.dp))

                MarketCategorySelector(
                    selectedCategory = selectedCategory,
                    onCategorySelected = onCategorySelected,
                )
                Spacer(modifier = Modifier.height(10.dp))
                MarketRegionSelector(
                    selectedRegion = selectedRegion,
                    onRegionSelected = onRegionSelected,
                )

                Spacer(modifier = Modifier.height(22.dp))

                TharionSectionHeading(title = stringResource(R.string.analysis_symbol_input_label))
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(TharionPanelPrimary)
                        .border(1.dp, TharionPanelBorder, RoundedCornerShape(14.dp))
                        .padding(horizontal = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CandlestickChart,
                        contentDescription = null,
                        tint = TharionInkMuted,
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.CenterStart,
                    ) {
                        if (symbolQuery.isEmpty()) {
                            Text(
                                text = stringResource(R.string.analysis_symbol_input_placeholder),
                                style = TharionTypeTokens.BodySecondary,
                                color = TharionInkMuted,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        BasicTextField(
                            value = symbolQuery,
                            onValueChange = onSymbolQueryChanged,
                            singleLine = true,
                            textStyle = TharionTypeTokens.MarketLabel.copy(color = TharionInkPrimary),
                            cursorBrush = SolidColor(TharionSilverBright),
                            keyboardOptions = KeyboardOptions(
                                capitalization = KeyboardCapitalization.Characters,
                                imeAction = ImeAction.Go,
                            ),
                            keyboardActions = KeyboardActions(
                                onGo = { onOpenWorkspace(symbolQuery, selectedCategory, selectedRegion) },
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("analysis_symbol_input"),
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Surface(
                    onClick = { onOpenWorkspace(symbolQuery, selectedCategory, selectedRegion) },
                    shape = RoundedCornerShape(14.dp),
                    color = TharionPanelElevated,
                    border = BorderStroke(1.dp, TharionSilverHairline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("analysis_open_workspace_button"),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = stringResource(R.string.analysis_open_workspace_btn),
                            style = TharionTypeTokens.MarketLabel.copy(fontWeight = FontWeight.SemiBold),
                            color = TharionSilverBright,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(26.dp))

                TharionSectionHeading(title = stringResource(R.string.analysis_categories_label))
                Spacer(modifier = Modifier.height(8.dp))
                TharionSurfaceCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = TharionPanelPrimary,
                    borderColor = TharionPanelBorder,
                    cornerRadius = 18.dp,
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        MarketCategory.entries.forEachIndexed { index, category ->
                            val icon = when (category) {
                                MarketCategory.STOCKS -> Icons.Outlined.ShowChart
                                MarketCategory.CRYPTO -> Icons.Outlined.CurrencyBitcoin
                                MarketCategory.FOREX -> Icons.Outlined.CurrencyExchange
                            }
                            TharionSettingsRow(
                                icon = icon,
                                title = "${selectedRegion.label} ${category.label}",
                                subtitle = stringResource(R.string.analysis_category_row_caption),
                                onClick = { onOpenWorkspace(category.label, category, selectedRegion) },
                                modifier = Modifier.testTag("analysis_shell_${category.name.lowercase()}"),
                            )
                            if (index < MarketCategory.entries.lastIndex) {
                                HorizontalDivider(
                                    thickness = 0.75.dp,
                                    color = TharionHairline,
                                    modifier = Modifier.padding(horizontal = 16.dp),
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

private data class WorkspaceToolItem(
    val id: String,
    val labelRes: Int,
    val icon: ImageVector,
)

/**
 * Full-screen dedicated Analysis Workspace.
 * Dominant pure #000000 chart container with centered low-opacity "NO DATA FEED",
 * reserved timeframe rail, compact inactive tool rail, and Start Your Analysis trigger
 * featuring the original TharionLogoMark animation leading to an honest unavailable notice.
 */
@Composable
fun AnalysisWorkspaceScreen(
    symbolTitle: String,
    category: MarketCategory,
    region: MarketRegion,
    selectedTimeframe: AnalysisTimeframe,
    previewState: AnalysisPreviewState,
    onTimeframeSelected: (AnalysisTimeframe) -> Unit,
    onStartAnalysis: () -> Unit,
    onAnalysisAnimationFinished: () -> Unit,
    onDismissNotice: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val prefersReducedMotion = rememberPrefersReducedMotion()
    var activeToolHint by remember { mutableStateOf<String?>(null) }

    val tools = remember {
        listOf(
            WorkspaceToolItem("crosshair", R.string.analysis_tool_crosshair, Icons.Outlined.FilterCenterFocus),
            WorkspaceToolItem("draw", R.string.analysis_tool_draw, Icons.Outlined.Create),
            WorkspaceToolItem("indicators", R.string.analysis_tool_indicators, Icons.Outlined.Functions),
            WorkspaceToolItem("compare", R.string.analysis_tool_compare, Icons.Outlined.CompareArrows),
        )
    }

    LaunchedEffect(previewState, prefersReducedMotion) {
        if (previewState == AnalysisPreviewState.ANIMATING) {
            delay(if (prefersReducedMotion) 420L else 1150L)
            onAnalysisAnimationFinished()
        }
    }

    val logoScale: Float = if (previewState == AnalysisPreviewState.ANIMATING && !prefersReducedMotion) {
        val infiniteTransition = rememberInfiniteTransition(label = "analysis_logo_pulse")
        val scale by infiniteTransition.animateFloat(
            initialValue = 0.94f,
            targetValue = 1.08f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 520, easing = MotionTokens.EaseInOutRefined),
                repeatMode = RepeatMode.Reverse,
            ),
            label = "analysis_logo_scale",
        )
        scale
    } else {
        1f
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(TharionBlack)
            .navigationBarsPadding()
            .testTag("analysis_workspace_screen"),
    ) {
        TharionSubScreenHeader(
            title = symbolTitle,
            onBackClick = onBackClick,
            trailingContent = {
                TharionStatusPill(
                    label = "${region.label} · ${category.label}",
                    modifier = Modifier.padding(end = 10.dp),
                )
            },
        )

        // Reserved timeframe rail
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(TharionBlack)
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AnalysisTimeframe.entries.forEach { timeframe ->
                val isSelected = timeframe == selectedTimeframe
                val bgColor by animateColorAsState(
                    targetValue = if (isSelected) TharionSilverSoft else Color.Transparent,
                    animationSpec = tween(160, easing = MotionTokens.EaseInOutRefined),
                    label = "tf_bg_${timeframe.name}",
                )
                val textColor by animateColorAsState(
                    targetValue = if (isSelected) TharionSilverBright else TharionInkMuted,
                    animationSpec = tween(160, easing = MotionTokens.EaseInOutRefined),
                    label = "tf_text_${timeframe.name}",
                )
                Box(
                    modifier = Modifier
                        .height(48.dp)
                        .clickable { onTimeframeSelected(timeframe) }
                        .padding(horizontal = 4.dp)
                        .testTag("timeframe_${timeframe.name.lowercase()}"),
                    contentAlignment = Alignment.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .height(30.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(bgColor)
                            .border(
                                width = if (isSelected) 0.75.dp else 0.dp,
                                color = if (isSelected) TharionSilverHairline else Color.Transparent,
                                shape = RoundedCornerShape(8.dp),
                            )
                            .padding(horizontal = 12.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = timeframe.label,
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
        HorizontalDivider(thickness = 0.75.dp, color = TharionHairline)

        // Dominant pure #000000 chart viewport — zero fake candlesticks or lines
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(TharionBlack)
                .testTag("analysis_chart_viewport"),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(horizontal = 32.dp),
            ) {
                if (previewState == AnalysisPreviewState.ANIMATING) {
                    TharionLogoMark(
                        size = 56.dp,
                        showDepthElevation = true,
                        modifier = Modifier.scale(logoScale),
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    Text(
                        text = stringResource(R.string.analysis_running_label),
                        style = TharionTypeTokens.MetaCaption,
                        color = TharionSilver,
                    )
                } else {
                    Text(
                        text = stringResource(R.string.analysis_no_data_feed),
                        style = TharionTypeTokens.NoDataWatermark,
                        color = TharionInkPrimary,
                        modifier = Modifier
                            .alpha(0.26f)
                            .testTag("no_data_feed_watermark"),
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "${selectedTimeframe.label} · ${stringResource(R.string.analysis_chart_caption)}",
                        style = TharionTypeTokens.MetaCaption,
                        color = TharionInkMuted,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.alpha(0.75f),
                    )
                }
            }
        }

        // Honest notice shown after Start Your Analysis animation finishes
        AnimatedVisibility(
            visible = previewState == AnalysisPreviewState.ENGINE_UNAVAILABLE,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut(),
        ) {
            TharionSurfaceCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 8.dp)
                    .testTag("analysis_unavailable_notice"),
                containerColor = TharionPanelSecondary,
                borderColor = TharionSilverHairline,
                cornerRadius = 16.dp,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 14.dp, top = 12.dp, bottom = 12.dp, end = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = null,
                        tint = TharionSilver,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.analysis_unavailable_title),
                            style = TharionTypeTokens.MarketLabel.copy(fontWeight = FontWeight.SemiBold),
                            color = TharionInkPrimary,
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = stringResource(
                                R.string.analysis_unavailable_body,
                                symbolTitle,
                                selectedTimeframe.label,
                            ),
                            style = TharionTypeTokens.MetaCaption,
                            color = TharionInkSecondary,
                        )
                    }
                    TextButton(
                        onClick = onDismissNotice,
                        modifier = Modifier.testTag("analysis_dismiss_notice_button"),
                    ) {
                        Text(
                            text = stringResource(R.string.analysis_dismiss),
                            style = TharionTypeTokens.MetaCaption.copy(fontWeight = FontWeight.SemiBold),
                            color = TharionSilverBright,
                        )
                    }
                }
            }
        }

        // Inactive tool feedback line
        AnimatedVisibility(
            visible = activeToolHint != null && previewState != AnalysisPreviewState.ENGINE_UNAVAILABLE,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut(),
        ) {
            Text(
                text = activeToolHint.orEmpty(),
                style = TharionTypeTokens.MetaCaption,
                color = TharionInkMuted,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(TharionPanelPrimary)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
            )
        }

        HorizontalDivider(thickness = 0.75.dp, color = TharionHairline)

        // Reserved inactive tools rail
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(TharionBlack)
                .padding(horizontal = 8.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            tools.forEach { tool ->
                val label = stringResource(tool.labelRes)
                val hint = stringResource(R.string.analysis_tool_inactive_hint, label)
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { activeToolHint = hint }
                        .testTag("analysis_tool_${tool.id}"),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Icon(
                        imageVector = tool.icon,
                        contentDescription = label,
                        tint = TharionInkMuted,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = label,
                        style = TharionTypeTokens.NavLabel,
                        color = TharionInkMuted,
                        maxLines = 1,
                    )
                }
            }
        }

        // Bottom Start Your Analysis control using original TharionLogoMark
        Surface(
            onClick = {
                activeToolHint = null
                onStartAnalysis()
            },
            enabled = previewState != AnalysisPreviewState.ANIMATING,
            shape = RoundedCornerShape(16.dp),
            color = TharionPanelSecondary,
            border = BorderStroke(1.dp, TharionSilverHairline),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp)
                .height(54.dp)
                .testTag("start_analysis_button"),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                TharionLogoMark(
                    size = 26.dp,
                    showDepthElevation = false,
                    modifier = Modifier.scale(if (previewState == AnalysisPreviewState.ANIMATING) logoScale else 1f),
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = if (previewState == AnalysisPreviewState.ANIMATING) {
                        stringResource(R.string.analysis_running_label)
                    } else {
                        stringResource(R.string.analysis_start_cta)
                    },
                    style = TharionTypeTokens.MarketLabel.copy(fontWeight = FontWeight.SemiBold),
                    color = TharionSilverBright,
                )
            }
        }
    }
}
