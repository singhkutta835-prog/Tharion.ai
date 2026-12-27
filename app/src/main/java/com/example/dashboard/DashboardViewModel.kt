package com.example.dashboard

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class DashboardUiState(
    val selectedTab: DashboardTab = DashboardTab.MARKET,
    val backStack: List<DashboardRoute> = listOf(DashboardRoute.Home),
    val selectedCategory: MarketCategory = MarketCategory.STOCKS,
    val selectedRegion: MarketRegion = MarketRegion.GLOBAL,
    val selectedDiscoverFilter: DiscoverFilter = DiscoverFilter.ALL,
    val searchQuery: String = "",
    val searchCategoryFilter: MarketCategory? = null,
    val analysisSymbolQuery: String = "",
    val analysisCategory: MarketCategory = MarketCategory.STOCKS,
    val analysisRegion: MarketRegion = MarketRegion.GLOBAL,
    val selectedTimeframe: AnalysisTimeframe = AnalysisTimeframe.H1,
    val analysisPreviewState: AnalysisPreviewState = AnalysisPreviewState.IDLE,
    val statusSlots: List<MarketStatusSlot> = UnconnectedMarketDataContract.getMarketStatusSlots(
        MarketCategory.STOCKS,
        MarketRegion.GLOBAL,
    ),
) {
    val currentRoute: DashboardRoute
        get() = backStack.lastOrNull() ?: DashboardRoute.Home
}

enum class AnalysisPreviewState {
    IDLE,
    ANIMATING,
    ENGINE_UNAVAILABLE,
}

/**
 * Pure frontend state coordinator for the Phase 2 Tharion.AI dashboard shell.
 * Decoupled from authentication implementations and future market-data backends.
 */
class DashboardViewModel(
    private val marketDataContract: MarketDataContract = UnconnectedMarketDataContract,
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    fun selectTab(tab: DashboardTab) {
        _uiState.update { state ->
            state.copy(
                selectedTab = tab,
                backStack = listOf(DashboardRoute.Home),
            )
        }
    }

    fun selectCategory(category: MarketCategory) {
        _uiState.update { state ->
            state.copy(
                selectedCategory = category,
                analysisCategory = category,
                statusSlots = marketDataContract.getMarketStatusSlots(category, state.selectedRegion),
            )
        }
    }

    fun selectRegion(region: MarketRegion) {
        _uiState.update { state ->
            state.copy(
                selectedRegion = region,
                analysisRegion = region,
                statusSlots = marketDataContract.getMarketStatusSlots(state.selectedCategory, region),
            )
        }
    }

    fun selectDiscoverFilter(filter: DiscoverFilter) {
        _uiState.update { it.copy(selectedDiscoverFilter = filter) }
    }

    fun navigateTo(route: DashboardRoute) {
        _uiState.update { state ->
            if (state.currentRoute == route) {
                state
            } else {
                val nextStack = if (route == DashboardRoute.Home) {
                    listOf(DashboardRoute.Home)
                } else {
                    state.backStack.filterNot { it == route } + route
                }
                val resetPreview = if (route is DashboardRoute.AnalysisWorkspace) {
                    AnalysisPreviewState.IDLE
                } else {
                    state.analysisPreviewState
                }
                state.copy(
                    backStack = nextStack,
                    analysisPreviewState = resetPreview,
                )
            }
        }
    }

    /**
     * Pops the top overlay route, or returns to the Market tab when on a secondary tab.
     * Returns true if navigation was consumed, false if already at root Market tab.
     */
    fun navigateBack(): Boolean {
        val current = _uiState.value
        return when {
            current.backStack.size > 1 -> {
                _uiState.update { state ->
                    state.copy(
                        backStack = state.backStack.dropLast(1),
                        analysisPreviewState = AnalysisPreviewState.IDLE,
                    )
                }
                true
            }
            current.selectedTab != DashboardTab.MARKET -> {
                _uiState.update { it.copy(selectedTab = DashboardTab.MARKET) }
                true
            }
            else -> false
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun onSearchCategoryChanged(category: MarketCategory?) {
        _uiState.update { it.copy(searchCategoryFilter = category) }
    }

    fun onAnalysisSymbolQueryChanged(query: String) {
        _uiState.update { it.copy(analysisSymbolQuery = query) }
    }

    fun onAnalysisCategoryChanged(category: MarketCategory) {
        _uiState.update { it.copy(analysisCategory = category) }
    }

    fun onAnalysisRegionChanged(region: MarketRegion) {
        _uiState.update { it.copy(analysisRegion = region) }
    }

    fun openAnalysisWorkspace(
        symbol: String,
        category: MarketCategory = _uiState.value.analysisCategory,
        region: MarketRegion = _uiState.value.analysisRegion,
    ) {
        val sanitizedSymbol = symbol.trim().ifBlank { category.label }.uppercase()
        navigateTo(
            DashboardRoute.AnalysisWorkspace(
                symbolTitle = sanitizedSymbol,
                category = category,
                region = region,
            ),
        )
    }

    fun selectTimeframe(timeframe: AnalysisTimeframe) {
        _uiState.update { it.copy(selectedTimeframe = timeframe) }
    }

    fun startAnalysisPreview() {
        _uiState.update { state ->
            if (state.analysisPreviewState == AnalysisPreviewState.ANIMATING) {
                state
            } else {
                state.copy(analysisPreviewState = AnalysisPreviewState.ANIMATING)
            }
        }
    }

    fun finishAnalysisPreview() {
        _uiState.update { state ->
            if (state.analysisPreviewState == AnalysisPreviewState.ANIMATING) {
                state.copy(analysisPreviewState = AnalysisPreviewState.ENGINE_UNAVAILABLE)
            } else {
                state
            }
        }
    }

    fun dismissAnalysisNotice() {
        _uiState.update { it.copy(analysisPreviewState = AnalysisPreviewState.IDLE) }
    }
}
