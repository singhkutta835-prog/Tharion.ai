package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

/**
 * Tall, bold, condensed editorial sans-serif matching the strong vertical presence
 * and crisp legibility specified in the typography reference image.
 */
val TharionDisplayFontFamily = FontFamily(
    Font(R.font.fjalla_one, FontWeight.Normal),
    Font(R.font.fjalla_one, FontWeight.Medium),
    Font(R.font.fjalla_one, FontWeight.SemiBold),
    Font(R.font.fjalla_one, FontWeight.Bold),
)

/**
 * Clean, open neo-grotesque body font engineered for razor-sharp readability
 * across labels, form inputs, supporting copy, financial metadata, and buttons.
 */
val TharionBodyFontFamily = FontFamily(
    Font(R.font.inter, FontWeight.Normal),
    Font(R.font.inter, FontWeight.Medium),
    Font(R.font.inter, FontWeight.SemiBold),
    Font(R.font.inter, FontWeight.Bold),
)

/**
 * Centralized spacing tokens for Phase 2 workspace rhythm.
 */
object TharionSpacing {
    val ScreenHorizontal = 18.dp
    val SectionGap = 24.dp
    val ItemGap = 12.dp
    val CardPadding = 16.dp
    val HeaderHeight = 56.dp
    val BottomBarHeight = 64.dp
}

/**
 * Specialized typographic tokens that extend Material 3 Typography for brand and fintech roles.
 */
object TharionTypeTokens {
    // Preserved Phase 1 tokens
    val SplashWordmark = TextStyle(
        fontFamily = TharionDisplayFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 26.sp,
        lineHeight = 30.sp,
        letterSpacing = 3.2.sp,
    )

    val HeaderWordmark = TextStyle(
        fontFamily = TharionDisplayFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        lineHeight = 22.sp,
        letterSpacing = 2.0.sp,
    )

    val FooterCredit = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.6.sp,
    )

    val InputLabel = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.25.sp,
    )

    val InputText = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.5.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.1.sp,
    )

    val ButtonLabel = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.5.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.15.sp,
    )

    val HelperCaption = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.15.sp,
    )

    // Phase 2 institutional workspace typography roles
    val DashboardBrandWordmark = TextStyle(
        fontFamily = TharionDisplayFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp,
        lineHeight = 24.sp,
        letterSpacing = 2.2.sp,
    )

    val ScreenHeading = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        letterSpacing = (-0.35).sp,
    )

    val SectionHeading = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.5.sp,
        lineHeight = 20.sp,
        letterSpacing = (-0.1).sp,
    )

    val AnalysisHeading = TextStyle(
        fontFamily = TharionDisplayFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 21.sp,
        lineHeight = 24.sp,
        letterSpacing = 1.6.sp,
    )

    val SectionOverline = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 14.sp,
        letterSpacing = 1.1.sp,
    )

    val MarketLabel = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.5.sp,
        lineHeight = 19.sp,
        letterSpacing = (-0.05).sp,
    )

    val NumericValue = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.5.sp,
        lineHeight = 19.sp,
        letterSpacing = 0.1.sp,
        fontFeatureSettings = "tnum",
    )

    val BodySecondary = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 13.5.sp,
        lineHeight = 19.sp,
        letterSpacing = 0.05.sp,
    )

    val MetaCaption = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.5.sp,
        lineHeight = 15.sp,
        letterSpacing = 0.15.sp,
    )

    val StatusBadge = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.25.sp,
    )

    val NavLabel = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 13.sp,
        letterSpacing = 0.15.sp,
    )

    val NoDataWatermark = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.5.sp,
        lineHeight = 15.sp,
        letterSpacing = 2.6.sp,
    )
}

val TharionTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = TharionDisplayFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 44.sp,
        lineHeight = 48.sp,
        letterSpacing = (-0.2).sp,
    ),
    displayMedium = TextStyle(
        fontFamily = TharionDisplayFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 36.sp,
        lineHeight = 40.sp,
        letterSpacing = (-0.15).sp,
    ),
    headlineLarge = TextStyle(
        fontFamily = TharionDisplayFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 32.sp,
        lineHeight = 36.sp,
        letterSpacing = 0.1.sp,
    ),
    headlineMedium = TextStyle(
        fontFamily = TharionDisplayFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 26.sp,
        lineHeight = 30.sp,
        letterSpacing = 0.15.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp,
        letterSpacing = 0.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.1.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.5.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.1.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp,
    ),
    labelLarge = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.15.sp,
    ),
    labelMedium = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.2.sp,
    ),
    labelSmall = TextStyle(
        fontFamily = TharionBodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.3.sp,
    ),
)
