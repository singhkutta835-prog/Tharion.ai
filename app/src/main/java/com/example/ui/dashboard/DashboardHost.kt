package com.example.ui.dashboard

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.auth.AuthUser
import com.example.dashboard.DashboardRoute
import com.example.dashboard.DashboardTab
import com.example.dashboard.DashboardViewModel
import com.example.ui.dashboard.components.TharionBottomBar
import com.example.ui.dashboard.components.TharionTopHeader
import com.example.ui.dashboard.screens.AnalysisMarketSelectScreen
import com.example.ui.dashboard.screens.AnalysisWorkspaceScreen
import com.example.ui.dashboard.screens.AppearanceScreen
import com.example.ui.dashboard.screens.DiscoverScreen
import com.example.ui.dashboard.screens.MarketDashboardScreen
import com.example.ui.dashboard.screens.NotificationsScreen
import com.example.ui.dashboard.screens.PremiumScreen
import com.example.ui.dashboard.screens.PrivacyScreen
import com.example.ui.dashboard.screens.ProfileScreen
import com.example.ui.dashboard.screens.SearchScreen
import com.example.ui.dashboard.screens.TharionAiScreen
import com.example.ui.dashboard.screens.WatchlistScreen
import com.example.ui.motion.MotionTokens
import com.example.ui.motion.rememberPrefersReducedMotion
import com.example.ui.theme.TharionBlack

/**
 * Main authenticated dashboard container wiring DashboardViewModel, BackHandler,
 * per-tab preserved ScrollStates, and differentiated motion transitions.
 */
@Composable
fun DashboardHost(
    currentUser: AuthUser?,
    onSignOut: () -> Unit,
    modifier: Modifier = Modifier,
    dashboardViewModel: DashboardViewModel = viewModel(),
) {
    val uiState by dashboardViewModel.uiState.collectAsStateWithLifecycle()
    val prefersReducedMotion = rememberPrefersReducedMotion()

    // Preserve vertical scroll position independently across all 4 tabs
    val marketScroll = rememberScrollState()
    val watchlistScroll = rememberScrollState()
    val aiScroll = rememberScrollState()
    val discoverScroll = rememberScrollState()

    val canConsumeBack = uiState.backStack.size > 1 || uiState.selectedTab != DashboardTab.MARKET
    BackHandler(enabled = canConsumeBack) {
        dashboardViewModel.navigateBack()
    }

    val userInitial = (currentUser?.displayName?.takeIf { it.isNotBlank() } ?: currentUser?.email)
        ?.firstOrNull()
        ?.toString()

    AnimatedContent(
        targetState = uiState.currentRoute,
        transitionSpec = {
            if (prefersReducedMotion) {
                fadeIn(animationSpec = tween(150)) togetherWith fadeOut(animationSpec = tween(120))
            } else {
                when {
                    targetState == DashboardRoute.Profile && initialState == DashboardRoute.Home -> {
                        (fadeIn(tween(260, easing = MotionTokens.EaseOutQuint)) +
                            scaleIn(
                                initialScale = 0.90f,
                                transformOrigin = TransformOrigin(0.92f, 0.06f),
                                animationSpec = tween(280, easing = MotionTokens.EaseOutQuint),
                            )) togetherWith fadeOut(tween(180, easing = MotionTokens.EaseInOutRefined))
                    }
                    initialState == DashboardRoute.Profile && targetState == DashboardRoute.Home -> {
                        fadeIn(tween(200, easing = MotionTokens.EaseOutQuint)) togetherWith
                            (fadeOut(tween(200, easing = MotionTokens.EaseInOutRefined)) +
                                scaleOut(
                                    targetScale = 0.90f,
                                    transformOrigin = TransformOrigin(0.92f, 0.06f),
                                    animationSpec = tween(220, easing = MotionTokens.EaseInOutRefined),
                                ))
                    }
                    targetState != DashboardRoute.Home && initialState != DashboardRoute.Home &&
                        targetState.routeDepth() < initialState.routeDepth() -> {
                        (fadeIn(tween(220, easing = MotionTokens.EaseOutQuint)) +
                            slideInHorizontally(
                                initialOffsetX = { -it / 10 },
                                animationSpec = tween(240, easing = MotionTokens.EaseOutQuint),
                            )) togetherWith
                            (fadeOut(tween(180, easing = MotionTokens.EaseInOutRefined)) +
                                slideOutHorizontally(
                                    targetOffsetX = { it / 8 },
                                    animationSpec = tween(200, easing = MotionTokens.EaseInOutRefined),
                                ))
                    }
                    targetState == DashboardRoute.Home -> {
                        fadeIn(tween(200, easing = MotionTokens.EaseOutQuint)) togetherWith
                            (fadeOut(tween(180, easing = MotionTokens.EaseInOutRefined)) +
                                slideOutHorizontally(
                                    targetOffsetX = { it / 10 },
                                    animationSpec = tween(220, easing = MotionTokens.EaseInOutRefined),
                                ))
                    }
                    else -> {
                        (fadeIn(tween(240, easing = MotionTokens.EaseOutQuint)) +
                            slideInHorizontally(
                                initialOffsetX = { it / 8 },
                                animationSpec = tween(260, easing = MotionTokens.EaseOutQuint),
                            )) togetherWith fadeOut(tween(160, easing = MotionTokens.EaseInOutRefined))
                    }
                }
            }
        },
        modifier = modifier
            .fillMaxSize()
            .background(TharionBlack),
        label = "dashboard_route_transition",
    ) { route ->
        when (route) {
            DashboardRoute.Home -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(TharionBlack),
                ) {
                    TharionTopHeader(
                        userInitial = userInitial,
                        onSearchClick = { dashboardViewModel.navigateTo(DashboardRoute.Search) },
                        onNotificationsClick = { dashboardViewModel.navigateTo(DashboardRoute.Notifications) },
                        onProfileClick = { dashboardViewModel.navigateTo(DashboardRoute.Profile) },
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1f),
                    ) {
                        AnimatedContent(
                            targetState = uiState.selectedTab,
                            transitionSpec = {
                                if (prefersReducedMotion) {
                                    fadeIn(tween(120)) togetherWith fadeOut(tween(100))
                                } else {
                                    fadeIn(tween(220, easing = MotionTokens.EaseOutQuint)) togetherWith
                                        fadeOut(tween(160, easing = MotionTokens.EaseInOutRefined))
                                }
                            },
                            label = "dashboard_tab_crossfade",
                        ) { tab ->
                            when (tab) {
                                DashboardTab.MARKET -> MarketDashboardScreen(
                                    uiState = uiState,
                                    scrollState = marketScroll,
                                    onCategorySelected = dashboardViewModel::selectCategory,
                                    onRegionSelected = dashboardViewModel::selectRegion,
                                    onOpenAnalysis = {
                                        dashboardViewModel.navigateTo(DashboardRoute.AnalysisMarketSelect)
                                    },
                                    onOpenSearch = {
                                        dashboardViewModel.navigateTo(DashboardRoute.Search)
                                    },
                                )

                                DashboardTab.WATCHLIST -> WatchlistScreen(
                                    scrollState = watchlistScroll,
                                    onBrowseMarketsClick = {
                                        dashboardViewModel.navigateTo(DashboardRoute.Search)
                                    },
                                )

                                DashboardTab.THARION_AI -> TharionAiScreen(
                                    scrollState = aiScroll,
                                )

                                DashboardTab.DISCOVER -> DiscoverScreen(
                                    selectedFilter = uiState.selectedDiscoverFilter,
                                    scrollState = discoverScroll,
                                    onFilterSelected = dashboardViewModel::selectDiscoverFilter,
                                )
                            }
                        }
                    }

                    TharionBottomBar(
                        selectedTab = uiState.selectedTab,
                        onTabSelected = dashboardViewModel::selectTab,
                    )
                }
            }

            DashboardRoute.Search -> SearchScreen(
                query = uiState.searchQuery,
                selectedCategory = uiState.searchCategoryFilter,
                onQueryChanged = dashboardViewModel::onSearchQueryChanged,
                onCategoryChanged = dashboardViewModel::onSearchCategoryChanged,
                onOpenSymbolInWorkspace = { symbol, category ->
                    dashboardViewModel.openAnalysisWorkspace(
                        symbol = symbol,
                        category = category,
                        region = uiState.selectedRegion,
                    )
                },
                onBackClick = { dashboardViewModel.navigateBack() },
            )

            DashboardRoute.Notifications -> NotificationsScreen(
                onBackClick = { dashboardViewModel.navigateBack() },
            )

            DashboardRoute.Profile -> ProfileScreen(
                currentUser = currentUser,
                onOpenPremium = { dashboardViewModel.navigateTo(DashboardRoute.Premium) },
                onOpenAppearance = { dashboardViewModel.navigateTo(DashboardRoute.Appearance) },
                onOpenPrivacy = { dashboardViewModel.navigateTo(DashboardRoute.Privacy) },
                onSignOutConfirmed = onSignOut,
                onBackClick = { dashboardViewModel.navigateBack() },
            )

            DashboardRoute.Premium -> PremiumScreen(
                onBackClick = { dashboardViewModel.navigateBack() },
            )

            DashboardRoute.Appearance -> AppearanceScreen(
                onBackClick = { dashboardViewModel.navigateBack() },
            )

            DashboardRoute.Privacy -> PrivacyScreen(
                onBackClick = { dashboardViewModel.navigateBack() },
            )

            DashboardRoute.AnalysisMarketSelect -> AnalysisMarketSelectScreen(
                symbolQuery = uiState.analysisSymbolQuery,
                selectedCategory = uiState.analysisCategory,
                selectedRegion = uiState.analysisRegion,
                onSymbolQueryChanged = dashboardViewModel::onAnalysisSymbolQueryChanged,
                onCategorySelected = dashboardViewModel::onAnalysisCategoryChanged,
                onRegionSelected = dashboardViewModel::onAnalysisRegionChanged,
                onOpenWorkspace = dashboardViewModel::openAnalysisWorkspace,
                onBackClick = { dashboardViewModel.navigateBack() },
            )

            is DashboardRoute.AnalysisWorkspace -> AnalysisWorkspaceScreen(
                symbolTitle = route.symbolTitle,
                category = route.category,
                region = route.region,
                selectedTimeframe = uiState.selectedTimeframe,
                previewState = uiState.analysisPreviewState,
                onTimeframeSelected = dashboardViewModel::selectTimeframe,
                onStartAnalysis = dashboardViewModel::startAnalysisPreview,
                onAnalysisAnimationFinished = dashboardViewModel::finishAnalysisPreview,
                onDismissNotice = dashboardViewModel::dismissAnalysisNotice,
                onBackClick = { dashboardViewModel.navigateBack() },
            )
        }
    }
}

private fun DashboardRoute.routeDepth(): Int = when (this) {
    DashboardRoute.Home -> 0
    DashboardRoute.Search,
    DashboardRoute.Notifications,
    DashboardRoute.Profile,
    DashboardRoute.AnalysisMarketSelect -> 1
    DashboardRoute.Premium,
    DashboardRoute.Appearance,
    DashboardRoute.Privacy,
    is DashboardRoute.AnalysisWorkspace -> 2
}
