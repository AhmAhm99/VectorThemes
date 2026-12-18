package com.aurora.themes.ui

import android.graphics.Bitmap
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.TextStyle as Ts
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.material3.Typography
import androidx.compose.ui.unit.isSpecified
import androidx.compose.ui.unit.sp
import com.aurora.themes.model.FontChoice
import com.aurora.themes.model.IconShape
import com.aurora.themes.model.ThemeConfig
import com.aurora.themes.model.WallpaperStyle
import kotlin.math.cos
import kotlin.math.sin

fun Long.c(): Color = Color(this)

fun FontChoice.family(): FontFamily = when (this) {
    FontChoice.DEFAULT -> FontFamily.Default
    FontChoice.SERIF -> FontFamily.Serif
    FontChoice.MONO -> FontFamily.Monospace
    FontChoice.CURSIVE -> FontFamily.Cursive
}

private val hexagon = GenericShape { size, _ ->
    val cx = size.width / 2f
    val cy = size.height / 2f
    val r = minOf(cx, cy)
    for (i in 0 until 6) {
        val a = Math.toRadians((60 * i - 90).toDouble())
        val x = cx + r * cos(a).toFloat()
        val y = cy + r * sin(a).toFloat()
        if (i == 0) moveTo(x, y) else lineTo(x, y)
    }
    close()
}

fun IconShape.toShape(): Shape = when (this) {
    IconShape.CIRCLE -> RoundedCornerShape(50)
    IconShape.SQUIRCLE -> RoundedCornerShape(36)
    IconShape.ROUNDED -> RoundedCornerShape(24)
    IconShape.SQUARE -> RoundedCornerShape(8)
    IconShape.TEARDROP -> RoundedCornerShape(topStartPercent = 50, topEndPercent = 50, bottomEndPercent = 10, bottomStartPercent = 50)
    IconShape.HEXAGON -> hexagon
    IconShape.CUT -> androidx.compose.foundation.shape.CutCornerShape(28)
    IconShape.LEAF -> RoundedCornerShape(topStartPercent = 50, topEndPercent = 10, bottomEndPercent = 50, bottomStartPercent = 10)
}

/** رسم الخلفية - يستخدم على الشاشة وعند تصديرها كخلفية للنظام. */
fun DrawScope.drawWallpaper(c: ThemeConfig) {
    val start = c.bgStart.c()
    val end = c.bgEnd.c()
    val w = size.width
    val h = size.height
    when (c.wallpaper) {
        WallpaperStyle.SOLID -> drawRect(start)
        WallpaperStyle.GRADIENT -> drawRect(
            Brush.linearGradient(listOf(start, end), Offset(0f, 0f), Offset(w * 0.5f, h))
        )
        WallpaperStyle.RADIAL -> drawRect(
            Brush.radialGradient(
                listOf(end, start),
                center = Offset(w / 2f, h * 0.3f),
                radius = maxOf(w, h) * 0.85f
            )
        )
        WallpaperStyle.MESH -> {
            drawRect(Brush.linearGradient(listOf(start, end), Offset(0f, 0f), Offset(w, h)))
            fun blob(color: Color, cx: Float, cy: Float, r: Float) = drawCircle(
                Brush.radialGradient(listOf(color.copy(alpha = 0.55f), Color.Transparent), Offset(cx, cy), r),
                radius = r,
                center = Offset(cx, cy)
            )
            blob(c.primary.c(), w * 0.15f, h * 0.18f, maxOf(w, h) * 0.55f)
            blob(c.secondary.c(), w * 0.9f, h * 0.45f, maxOf(w, h) * 0.5f)
            blob(c.primary.c(), w * 0.35f, h * 0.95f, maxOf(w, h) * 0.5f)
        }
    }
    // وهج ناري/ذهبي من الأسفل عند وجود شعار
    if (c.emblem.isNotBlank()) {
        drawRect(
            Brush.verticalGradient(
                listOf(Color.Transparent, c.primary.c().copy(alpha = 0.35f)),
                startY = h * 0.55f, endY = h
            )
        )
        drawIntoCanvas { canvas ->
            val paint = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
                textSize = w * (if (c.emblem.length > 2) 0.5f else 0.72f)
                textAlign = android.graphics.Paint.Align.CENTER
                alpha = 95
                color = c.secondary.c().toArgb()
                isFakeBoldText = true
            }
            canvas.nativeCanvas.drawText(c.emblem, w / 2f, h * 0.5f, paint)
        }
    }
}

/** يحول الخلفية إلى Bitmap بمقاس الشاشة لتعيينها كخلفية للنظام. */
fun renderWallpaper(c: ThemeConfig, width: Int, height: Int): Bitmap {
    val image = ImageBitmap(width, height)
    CanvasDrawScope().draw(
        Density(1f), LayoutDirection.Ltr, Canvas(image), Size(width.toFloat(), height.toFloat())
    ) { drawWallpaper(c) }
    return image.asAndroidBitmap()
}

@Composable
fun AuroraTheme(config: ThemeConfig, content: @Composable () -> Unit) {
    val scheme = remember(config) {
        if (config.darkMode) darkColorScheme(
            primary = config.primary.c(),
            secondary = config.secondary.c(),
            background = config.bgStart.c(),
            surface = config.surface.c(),
            onSurface = config.textColor.c(),
            onBackground = config.textColor.c(),
            surfaceVariant = config.surface.c(),
            onSurfaceVariant = config.textColor.c().copy(alpha = 0.75f)
        ) else lightColorScheme(
            primary = config.primary.c(),
            secondary = config.secondary.c(),
            background = config.bgStart.c(),
            surface = config.surface.c(),
            onSurface = config.textColor.c(),
            onBackground = config.textColor.c(),
            surfaceVariant = config.surface.c(),
            onSurfaceVariant = config.textColor.c().copy(alpha = 0.75f)
        )
    }
    val base = MaterialTheme.typography
    val typography = remember(config.font, config.fontScale) {
        fun Ts.scaled() = copy(
            fontFamily = config.font.family(),
            fontSize = if (fontSize.isSpecified) (fontSize.value * config.fontScale).sp else fontSize,
            lineHeight = if (lineHeight.isSpecified) (lineHeight.value * config.fontScale).sp else lineHeight
        )
        Typography(
            displayLarge = base.displayLarge.scaled(), displayMedium = base.displayMedium.scaled(),
            displaySmall = base.displaySmall.scaled(), headlineLarge = base.headlineLarge.scaled(),
            headlineMedium = base.headlineMedium.scaled(), headlineSmall = base.headlineSmall.scaled(),
            titleLarge = base.titleLarge.scaled(), titleMedium = base.titleMedium.scaled(),
            titleSmall = base.titleSmall.scaled(), bodyLarge = base.bodyLarge.scaled(),
            bodyMedium = base.bodyMedium.scaled(), bodySmall = base.bodySmall.scaled(),
            labelLarge = base.labelLarge.scaled(), labelMedium = base.labelMedium.scaled(),
            labelSmall = base.labelSmall.scaled()
        )
    }
    MaterialTheme(colorScheme = scheme, typography = typography, content = content)
}
