package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.LogoTileAmbientShadow
import com.example.ui.theme.LogoTileEdgeBottom
import com.example.ui.theme.LogoTileEdgeSide
import com.example.ui.theme.LogoTileHighlightTop
import com.example.ui.theme.LogoTileLavenderGlow
import com.example.ui.theme.LogoTileMarkShadow
import com.example.ui.theme.LogoTileRimLight
import com.example.ui.theme.LogoTileRimShadow
import com.example.ui.theme.LogoTileSurfaceBottom
import com.example.ui.theme.LogoTileSurfaceMid
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.withSign

/**
 * Renders the supplied original THARION.AI emblem inside a whitish,
 * Apple-icon-inspired dimensional ceramic squircle.
 *
 * Tile geometry, edge depth, and studio lighting are cached resolution-independent
 * vectors via drawWithCache so frames remain allocation-free during animation.
 */
@Composable
fun TharionLogoMark(
    modifier: Modifier = Modifier,
    size: Dp = 116.dp,
    showDepthElevation: Boolean = true,
) {
    val logoDescription = stringResource(R.string.cd_tharion_logo)
    val logoBitmap = ImageBitmap.imageResource(id = R.drawable.tharion_logo_mark)
    val markPadding = size * 0.135f
    val tileSizeDp = size
    val depthOffsetDp = remember(size, showDepthElevation) {
        if (showDepthElevation) size * 0.042f else 0.dp
    }

    Box(
        modifier = modifier
            .size(size)
            .semantics {
                contentDescription = logoDescription
                role = Role.Image
            },
        contentAlignment = Alignment.Center,
    ) {
        Spacer(
            modifier = Modifier
                .fillMaxSize()
                .drawWithCache {
                    val w = this.size.width
                    val h = this.size.height
                    val depthPx = if (showDepthElevation) depthOffsetDp.toPx() else 0f
                    val faceHeight = h - depthPx

                    val shadowBrush = Brush.radialGradient(
                        colors = listOf(LogoTileAmbientShadow, Color.Transparent),
                        center = Offset(w * 0.5f, h * 0.90f),
                        radius = w * 0.52f,
                    )
                    val ambientGlowBrush = Brush.radialGradient(
                        colors = listOf(LogoTileLavenderGlow, Color.Transparent),
                        center = Offset(w * 0.5f, h * 0.54f),
                        radius = w * 0.68f,
                    )
                    val baseSquircle = buildSquirclePath(
                        bounds = Rect(0f, 0f, w, faceHeight),
                        exponent = 4.6f,
                    )
                    val edgeBrush = Brush.horizontalGradient(
                        colorStops = arrayOf(
                            0.0f to LogoTileEdgeSide,
                            0.18f to LogoTileEdgeBottom,
                            0.5f to LogoTileEdgeSide,
                            0.82f to LogoTileEdgeBottom,
                            1.0f to LogoTileEdgeSide,
                        ),
                        startX = 0f,
                        endX = w,
                    )
                    val faceBrush = Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to LogoTileHighlightTop,
                            0.52f to LogoTileSurfaceMid,
                            1.0f to LogoTileSurfaceBottom,
                        ),
                        startY = 0f,
                        endY = faceHeight,
                    )
                    val topDomeSheen = Brush.radialGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.72f),
                            Color.White.copy(alpha = 0.0f),
                        ),
                        center = Offset(w * 0.5f, faceHeight * 0.04f),
                        radius = w * 0.72f,
                    )
                    val bottomInternalShade = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            LogoTileEdgeSide.copy(alpha = 0.24f),
                        ),
                        startY = faceHeight * 0.74f,
                        endY = faceHeight,
                    )
                    val rimBrush = Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to LogoTileRimLight,
                            0.45f to Color.White.copy(alpha = 0.36f),
                            1.0f to LogoTileRimShadow,
                        ),
                        startY = 0f,
                        endY = faceHeight,
                    )
                    val rimStroke = Stroke(width = (tileSizeDp.toPx() * 0.011f).coerceAtLeast(1f))

                    onDrawBehind {
                        // 1. Restrained ambient drop shadow & faint lavender bounce on pure black canvas
                        if (showDepthElevation) {
                            drawOval(
                                brush = shadowBrush,
                                topLeft = Offset(w * 0.02f, faceHeight * 0.18f + depthPx),
                                size = Size(w * 0.96f, h * 0.88f),
                            )
                            drawOval(
                                brush = ambientGlowBrush,
                                topLeft = Offset(-w * 0.14f, -h * 0.10f),
                                size = Size(w * 1.28f, h * 1.28f),
                            )
                        }

                        // 2. Machined side/bottom dimensional edge lip (physical thickness)
                        if (showDepthElevation && depthPx > 0.5f) {
                            translate(top = depthPx) {
                                drawPath(path = baseSquircle, brush = edgeBrush)
                            }
                        }

                        // 3. Primary whitish pearl-ceramic face
                        drawPath(path = baseSquircle, brush = faceBrush)

                        // 4. Controlled curved studio lighting clipped inside squircle
                        clipPath(baseSquircle) {
                            drawCircle(
                                brush = topDomeSheen,
                                center = Offset(w * 0.5f, faceHeight * 0.04f),
                                radius = w * 0.72f,
                            )
                            drawRect(
                                brush = bottomInternalShade,
                                topLeft = Offset(0f, faceHeight * 0.74f),
                                size = Size(w, faceHeight * 0.26f),
                            )
                        }

                        // 5. Crisp perimeter rim highlight
                        drawPath(path = baseSquircle, brush = rimBrush, style = rimStroke)
                    }
                },
        )

        // 6. Supplied THARION.AI original emblem — exact proportions preserved
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = depthOffsetDp)
                .padding(markPadding),
            contentAlignment = Alignment.Center,
        ) {
            if (showDepthElevation) {
                // Micro-offset ambient shadow lifting the mosaic mark softly off the whitish tile
                Image(
                    painter = painterResource(id = R.drawable.tharion_logo_mask),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    colorFilter = ColorFilter.tint(LogoTileMarkShadow),
                    modifier = Modifier
                        .fillMaxSize()
                        .offset(y = (size * 0.012f)),
                )
            }

            Image(
                bitmap = logoBitmap,
                contentDescription = null,
                contentScale = ContentScale.Fit,
                filterQuality = FilterQuality.High,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}

/**
 * Generates a continuous-curvature superellipse (squircle) path matching modern
 * Apple icon silhouettes without harsh tangent joins.
 */
private fun buildSquirclePath(
    bounds: Rect,
    exponent: Float = 4.6f,
    segments: Int = 96,
): Path {
    val path = Path()
    val rx = bounds.width / 2f
    val ry = bounds.height / 2f
    val cx = bounds.center.x
    val cy = bounds.center.y
    val power = 2.0 / exponent.toDouble()

    for (i in 0..segments) {
        val theta = (2.0 * PI * i) / segments
        val cosT = cos(theta)
        val sinT = sin(theta)
        val x = cx + (abs(cosT).pow(power) * rx).withSign(cosT).toFloat()
        val y = cy + (abs(sinT).pow(power) * ry).withSign(sinT).toFloat()
        if (i == 0) {
            path.moveTo(x, y)
        } else {
            path.lineTo(x, y)
        }
    }
    path.close()
    return path
}
