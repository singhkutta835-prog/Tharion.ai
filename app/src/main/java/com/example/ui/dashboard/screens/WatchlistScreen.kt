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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.dashboard.components.TharionEmptyStateCard
import com.example.ui.theme.TharionInkPrimary
import com.example.ui.theme.TharionInkSecondary
import com.example.ui.theme.TharionSpacing
import com.example.ui.theme.TharionTypeTokens

/**
 * Watchlist tab presenting a refined honest empty state until persistence
 * and live market quotes are introduced in a future phase.
 */
@Composable
fun WatchlistScreen(
    scrollState: ScrollState,
    onBrowseMarketsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .testTag("watchlist_screen"),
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
                text = stringResource(R.string.watchlist_title),
                style = TharionTypeTokens.ScreenHeading,
                color = TharionInkPrimary,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = stringResource(R.string.watchlist_subtitle),
                style = TharionTypeTokens.BodySecondary,
                color = TharionInkSecondary,
            )
            Spacer(modifier = Modifier.height(24.dp))

            TharionEmptyStateCard(
                icon = Icons.Outlined.BookmarkBorder,
                title = stringResource(R.string.watchlist_empty_title),
                body = stringResource(R.string.watchlist_empty_body),
                actionLabel = stringResource(R.string.watchlist_browse_cta),
                actionTestTag = "watchlist_browse_button",
                onActionClick = onBrowseMarketsClick,
            )

            Spacer(modifier = Modifier.height(28.dp))
        }
    }
}
