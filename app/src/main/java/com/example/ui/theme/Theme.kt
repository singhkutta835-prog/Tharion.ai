package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val TharionDarkColorScheme = darkColorScheme(
    primary = TharionCtaBackground,
    onPrimary = TharionCtaContent,
    primaryContainer = TharionLavenderTint,
    onPrimaryContainer = TharionLavender,
    secondary = TharionLavender,
    onSecondary = TharionBlack,
    secondaryContainer = TharionSurfaceElevated,
    onSecondaryContainer = TharionTextPrimary,
    tertiary = TharionLavenderDeep,
    onTertiary = TharionTextPrimary,
    background = TharionBlack,
    onBackground = TharionTextPrimary,
    surface = TharionBlack,
    onSurface = TharionTextPrimary,
    surfaceVariant = TharionSurface,
    onSurfaceVariant = TharionTextSecondary,
    outline = TharionBorderSubtle,
    outlineVariant = TharionBorderMuted,
    error = TharionError,
    onError = TharionBlack,
    errorContainer = TharionSurfaceElevated,
    onErrorContainer = TharionError,
)

/**
 * Original THARION.AI visual identity theme.
 * Deliberately disables Material You dynamic color so brand contrast, typography,
 * and surface precision remain consistent across all devices.
 */
@Composable
fun TharionTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = TharionDarkColorScheme,
        typography = TharionTypography,
        shapes = TharionShapes,
        content = content,
    )
}
