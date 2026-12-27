package com.example.dashboard

/**
 * Exact four main bottom-navigation destinations for Tharion.AI Phase 2.
 */
enum class DashboardTab {
    MARKET,
    WATCHLIST,
    THARION_AI,
    DISCOVER,
}

/**
 * Exact three primary market categories.
 */
enum class MarketCategory(val label: String) {
    STOCKS("Stocks"),
    CRYPTO("Crypto"),
    FOREX("Forex"),
}

/**
 * Exact three market region filters.
 */
enum class MarketRegion(val label: String) {
    INDIA("India"),
    US("US"),
    GLOBAL("Global"),
}

/**
 * Discover news category filter tabs (presentational only for Phase 2).
 */
enum class DiscoverFilter(val label: String) {
    ALL("All"),
    MACRO("Macro"),
    EQUITIES("Equities"),
    CRYPTO("Crypto"),
}

/**
 * Reserved timeframe slots displayed in the Analysis Workspace.
 * Interactive selection updates UI state only until a live chart engine is connected.
 */
enum class AnalysisTimeframe(val label: String) {
    M1("1m"),
    M5("5m"),
    M15("15m"),
    H1("1H"),
    H4("4H"),
    D1("1D"),
}

/**
 * Overlay routes pushed on top of the main bottom-navigation shell.
 * Kept explicitly typed so future phases can connect live providers without UI rewrites.
 */
sealed interface DashboardRoute {
    data object Home : DashboardRoute
    data object Search : DashboardRoute
    data object Notifications : DashboardRoute
    data object Profile : DashboardRoute
    data object Premium : DashboardRoute
    data object Appearance : DashboardRoute
    data object Privacy : DashboardRoute
    data object AnalysisMarketSelect : DashboardRoute
    data class AnalysisWorkspace(
        val symbolTitle: String,
        val category: MarketCategory,
        val region: MarketRegion,
    ) : DashboardRoute
}

/**
 * Presentational placeholder slot for the two Market Status cards.
 * Never holds fabricated exchange hours or live/closed statuses.
 */
data class MarketStatusSlot(
    val id: String,
    val title: String,
    val statusBadge: String,
    val primaryText: String,
    val secondaryText: String,
)

/**
 * Future-phase integration boundary for real market symbol search, movers,
 * and market status providers. No live implementation is attached in Phase 2.
 */
interface MarketDataContract {
    fun getMarketStatusSlots(category: MarketCategory, region: MarketRegion): List<MarketStatusSlot>
}

object UnconnectedMarketDataContract : MarketDataContract {
    override fun getMarketStatusSlots(
        category: MarketCategory,
        region: MarketRegion,
    ): List<MarketStatusSlot> = listOf(
        MarketStatusSlot(
            id = "primary_session",
            title = "${region.label} ${category.label}",
            statusBadge = "Unavailable",
            primaryText = "No data feed",
            secondaryText = "Session status pending provider",
        ),
        MarketStatusSlot(
            id = "feed_connectivity",
            title = "Market Feed",
            statusBadge = "Offline",
            primaryText = "Not connected",
            secondaryText = "Live telemetry arrives in a later phase",
        ),
    )
}
