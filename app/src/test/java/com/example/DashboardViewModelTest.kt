package com.example

import com.example.dashboard.AnalysisPreviewState
import com.example.dashboard.AnalysisTimeframe
import com.example.dashboard.DashboardRoute
import com.example.dashboard.DashboardTab
import com.example.dashboard.DashboardViewModel
import com.example.dashboard.DiscoverFilter
import com.example.dashboard.MarketCategory
import com.example.dashboard.MarketRegion
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DashboardViewModelTest {

    @Test
    fun initialState_isNeutralMarketDashboardWithTwoStatusSlots() {
        val vm = DashboardViewModel()
        val state = vm.uiState.value

        assertEquals(DashboardTab.MARKET, state.selectedTab)
        assertEquals(DashboardRoute.Home, state.currentRoute)
        assertEquals(MarketCategory.STOCKS, state.selectedCategory)
        assertEquals(MarketRegion.GLOBAL, state.selectedRegion)
        assertEquals(2, state.statusSlots.size)
        assertEquals("Unavailable", state.statusSlots[0].statusBadge)
        assertEquals("Offline", state.statusSlots[1].statusBadge)
    }

    @Test
    fun selectCategoryAndRegion_updatesStatusSlotTitlesWithoutFakeTelemetry() {
        val vm = DashboardViewModel()

        vm.selectCategory(MarketCategory.CRYPTO)
        vm.selectRegion(MarketRegion.INDIA)

        val state = vm.uiState.value
        assertEquals(MarketCategory.CRYPTO, state.selectedCategory)
        assertEquals(MarketRegion.INDIA, state.selectedRegion)
        assertEquals("India Crypto", state.statusSlots[0].title)
        assertEquals("Unavailable", state.statusSlots[0].statusBadge)
        assertEquals("No data feed", state.statusSlots[0].primaryText)
        assertEquals(2, state.statusSlots.size)
    }

    @Test
    fun navigateBack_popsOverlaysThenReturnsToMarketTab() {
        val vm = DashboardViewModel()

        vm.selectTab(DashboardTab.WATCHLIST)
        vm.navigateTo(DashboardRoute.Profile)
        vm.navigateTo(DashboardRoute.Premium)

        assertEquals(DashboardRoute.Premium, vm.uiState.value.currentRoute)
        assertTrue(vm.navigateBack())
        assertEquals(DashboardRoute.Profile, vm.uiState.value.currentRoute)
        assertTrue(vm.navigateBack())
        assertEquals(DashboardRoute.Home, vm.uiState.value.currentRoute)
        assertEquals(DashboardTab.WATCHLIST, vm.uiState.value.selectedTab)
        assertTrue(vm.navigateBack())
        assertEquals(DashboardTab.MARKET, vm.uiState.value.selectedTab)
        assertFalse(vm.navigateBack())
    }

    @Test
    fun selectTab_clearsOverlayBackStack() {
        val vm = DashboardViewModel()

        vm.navigateTo(DashboardRoute.Search)
        vm.selectTab(DashboardTab.THARION_AI)

        assertEquals(DashboardRoute.Home, vm.uiState.value.currentRoute)
        assertEquals(DashboardTab.THARION_AI, vm.uiState.value.selectedTab)
    }

    @Test
    fun openAnalysisWorkspace_sanitizesSymbolAndResetsPreviewState() {
        val vm = DashboardViewModel()

        vm.openAnalysisWorkspace("  aapl ", MarketCategory.STOCKS, MarketRegion.US)
        val route = vm.uiState.value.currentRoute as DashboardRoute.AnalysisWorkspace
        assertEquals("AAPL", route.symbolTitle)
        assertEquals(MarketCategory.STOCKS, route.category)
        assertEquals(MarketRegion.US, route.region)
        assertEquals(AnalysisPreviewState.IDLE, vm.uiState.value.analysisPreviewState)

        vm.openAnalysisWorkspace("   ", MarketCategory.FOREX, MarketRegion.GLOBAL)
        val fallbackRoute = vm.uiState.value.currentRoute as DashboardRoute.AnalysisWorkspace
        assertEquals("FOREX", fallbackRoute.symbolTitle)
    }

    @Test
    fun analysisPreviewLifecycle_transitionsHonestlyToEngineUnavailable() {
        val vm = DashboardViewModel()

        vm.selectTimeframe(AnalysisTimeframe.H4)
        assertEquals(AnalysisTimeframe.H4, vm.uiState.value.selectedTimeframe)

        vm.startAnalysisPreview()
        assertEquals(AnalysisPreviewState.ANIMATING, vm.uiState.value.analysisPreviewState)

        vm.finishAnalysisPreview()
        assertEquals(AnalysisPreviewState.ENGINE_UNAVAILABLE, vm.uiState.value.analysisPreviewState)

        vm.dismissAnalysisNotice()
        assertEquals(AnalysisPreviewState.IDLE, vm.uiState.value.analysisPreviewState)
    }

    @Test
    fun discoverFilterSelection_updatesState() {
        val vm = DashboardViewModel()

        vm.selectDiscoverFilter(DiscoverFilter.MACRO)
        assertEquals(DiscoverFilter.MACRO, vm.uiState.value.selectedDiscoverFilter)
    }
}
