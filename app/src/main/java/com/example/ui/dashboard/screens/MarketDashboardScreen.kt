package com.example.ui.dashboard.screens

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.dashboard.DashboardUiState
import com.example.dashboard.MarketCategory
import com.example.dashboard.MarketRegion
import com.example.ui.dashboard.components.MarketCategorySelector
import com.example.ui.dashboard.components.MarketMoversSection
import com.example.ui.dashboard.components.MarketRegionSelector
import com.example.ui.dashboard.components.MarketStatusSection
import com.example.ui.dashboard.components.TharionAnalysisEntryCard
import com.example.ui.theme.TharionSpacing

/**
 * Primary home dashboard presenting the market category/region selectors,
 * exact 2 neutral market status cards, THARION ANALYSIS entry card, and
 * structural Market Movers table.
 */
@Composable
fun MarketDashboardScreen(
    uiState: DashboardUiState,
    scrollState: ScrollState,
    onCategorySelected: (MarketCategory) -> Unit,
    onRegionSelected: (MarketRegion) -> Unit,
    onOpenAnalysis: () -> Unit,
    onOpenSearch: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .testTag("market_dashboard_screen"),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp)
                .padding(horizontal = TharionSpacing.ScreenHorizontal),
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            MarketCategorySelector(
                selectedCategory = uiState.selectedCategory,
                onCategorySelected = onCategorySelected,
            )

            Spacer(modifier = Modifier.height(10.dp))

            MarketRegionSelector(
                selectedRegion = uiState.selectedRegion,
                onRegionSelected = onRegionSelected,
            )

            Spacer(modifier = Modifier.height(20.dp))

            MarketStatusSection(statusSlots = uiState.statusSlots)

            Spacer(modifier = Modifier.height(22.dp))

            TharionAnalysisEntryCard(onOpenAnalysis = onOpenAnalysis)

            Spacer(modifier = Modifier.height(26.dp))

            MarketMoversSection(
                category = uiState.selectedCategory,
                region = uiState.selectedRegion,
                onBrowseClick = onOpenSearch,
            )

            Spacer(modifier = Modifier.height(28.dp))
        }
    }
}
