package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import com.example.ui.theme.TharionBlack

/**
 * Screen Three — Intentionally empty pure black initial application screen for Phase 1.
 * No UI elements, navigation, or placeholder widgets belong here until Phase 2 is specified.
 */
@Composable
fun InitialBlackScreen(
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(TharionBlack)
            .testTag("initial_black_screen"),
    )
}
