package com.aurora.themes.model

/** ثيمات جاهزة بتصاميم مختلفة تماما. */
object Presets {
    val all: List<ThemeConfig> = listOf(
        ThemeConfig(), // Aurora

        ThemeConfig(
            name = "Midnight • منتصف الليل",
            primary = 0xFF4DA3FF, secondary = 0xFF9AD0FF,
            bgStart = 0xFF02040A, bgEnd = 0xFF0B1A33, surface = 0xFF0F1A2E,
            iconShape = IconShape.CIRCLE, wallpaper = WallpaperStyle.RADIAL
        ),
        ThemeConfig(
            name = "Sakura • ساكورا",
            darkMode = false,
            primary = 0xFFE6457E, secondary = 0xFFFFB3C9,
            bgStart = 0xFFFFE9F0, bgEnd = 0xFFFFB8D1, textColor = 0xFF3A1222, surface = 0xFFFFFFFF,
            iconShape = IconShape.TEARDROP, wallpaper = WallpaperStyle.MESH,
            glassAlpha = 0.7f, shadow = 0.3f
        ),
        ThemeConfig(
            name = "Ocean • المحيط",
            primary = 0xFF00D1D1, secondary = 0xFF3D8BFF,
            bgStart = 0xFF021B2B, bgEnd = 0xFF006A8E, surface = 0xFF06324A,
            iconShape = IconShape.ROUNDED, wallpaper = WallpaperStyle.GRADIENT
        ),
        ThemeConfig(
            name = "Forest • الغابة",
            primary = 0xFF6BE675, secondary = 0xFFC8F26B,
            bgStart = 0xFF08150C, bgEnd = 0xFF1F5130, surface = 0xFF10281A,
            iconShape = IconShape.HEXAGON, wallpaper = WallpaperStyle.RADIAL,
            font = FontChoice.SERIF
        ),
        ThemeConfig(
            name = "Sunset • الغروب",
            primary = 0xFFFF7A45, secondary = 0xFFFFC857,
            bgStart = 0xFF2B0B3F, bgEnd = 0xFFFF6B4A, surface = 0xFF3A1550,
            iconShape = IconShape.CIRCLE, wallpaper = WallpaperStyle.GRADIENT,
            clockStyle = ClockStyle.BIG
        ),
        ThemeConfig(
            name = "Mono • أحادي",
            darkMode = false,
            primary = 0xFF111111, secondary = 0xFF666666,
            bgStart = 0xFFF4F4F2, bgEnd = 0xFFDCDCD6, textColor = 0xFF111111, surface = 0xFFFFFFFF,
            iconShape = IconShape.SQUARE, iconTint = IconTint.MONO, iconPlate = true,
            wallpaper = WallpaperStyle.SOLID, cornerPercent = 8, shadow = 0.2f, glassAlpha = 0.85f,
            font = FontChoice.MONO, dockStyle = DockStyle.SOLID
        ),
        ThemeConfig(
            name = "Neon • نيون",
            primary = 0xFFFF2BD6, secondary = 0xFF00F0FF,
            bgStart = 0xFF05000F, bgEnd = 0xFF2A0050, surface = 0xFF14002B,
            iconShape = IconShape.SQUIRCLE, iconTint = IconTint.ACCENT, iconPlate = true,
            wallpaper = WallpaperStyle.MESH, glassAlpha = 0.35f, dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Desert • الصحراء",
            darkMode = false,
            primary = 0xFFB5651D, secondary = 0xFFE0A458,
            bgStart = 0xFFFFF1D6, bgEnd = 0xFFE7B97A, textColor = 0xFF3B2410, surface = 0xFFFFF8EA,
            iconShape = IconShape.ROUNDED, wallpaper = WallpaperStyle.GRADIENT,
            font = FontChoice.SERIF, glassAlpha = 0.75f
        ),
        ThemeConfig(
            name = "Royal • ملكي",
            primary = 0xFFFFC94D, secondary = 0xFFB98CFF,
            bgStart = 0xFF14052B, bgEnd = 0xFF3B0F6B, surface = 0xFF220A44,
            iconShape = IconShape.TEARDROP, wallpaper = WallpaperStyle.RADIAL,
            font = FontChoice.SERIF, dockStyle = DockStyle.FLOATING
        )
    )
}
