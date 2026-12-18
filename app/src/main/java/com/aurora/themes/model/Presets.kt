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
        ),
        ThemeConfig(
            name = "Fire Eagle • النسر الناري",
            primary = 0xFFFF5A1F, secondary = 0xFFFFB000,
            bgStart = 0xFF1A0500, bgEnd = 0xFF8A1C00, surface = 0xFF2A0A02,
            iconShape = IconShape.CUT, wallpaper = WallpaperStyle.MESH,
            emblem = "🦅", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Golden Eagle • النسر الذهبي",
            primary = 0xFFFFC94D, secondary = 0xFFFFE9A0,
            bgStart = 0xFF161000, bgEnd = 0xFF6B4A00, surface = 0xFF241A00,
            iconShape = IconShape.HEXAGON, wallpaper = WallpaperStyle.MESH,
            emblem = "🦅", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Fire Lion • الأسد الناري",
            primary = 0xFFFF8A00, secondary = 0xFFFFD000,
            bgStart = 0xFF2B1200, bgEnd = 0xFF9C3D00, surface = 0xFF3A1A04,
            iconShape = IconShape.SQUIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "🦁", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Golden Lion • الأسد الذهبي",
            primary = 0xFFF5B700, secondary = 0xFFFFE27A,
            bgStart = 0xFF1C1400, bgEnd = 0xFF7A5600, surface = 0xFF2C2000,
            iconShape = IconShape.ROUNDED, wallpaper = WallpaperStyle.MESH,
            emblem = "🦁", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Fire Tiger • النمر الناري",
            primary = 0xFFFF6B00, secondary = 0xFFFFC300,
            bgStart = 0xFF0D0D0D, bgEnd = 0xFFB34700, surface = 0xFF1E1208,
            iconShape = IconShape.LEAF, wallpaper = WallpaperStyle.MESH,
            emblem = "🐯", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Golden Tiger • النمر الذهبي",
            primary = 0xFFFFB300, secondary = 0xFFFFF0A8,
            bgStart = 0xFF120D00, bgEnd = 0xFF8A5A00, surface = 0xFF241800,
            iconShape = IconShape.CUT, wallpaper = WallpaperStyle.MESH,
            emblem = "🐯", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Inferno • الجحيم",
            primary = 0xFFFF2D2D, secondary = 0xFFFF9A3D,
            bgStart = 0xFF120000, bgEnd = 0xFF8F0A0A, surface = 0xFF2B0505,
            iconShape = IconShape.TEARDROP, wallpaper = WallpaperStyle.MESH,
            emblem = "🔥", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Gold • الذهب",
            primary = 0xFFFFCC33, secondary = 0xFFFFF1B5,
            bgStart = 0xFF0F0B00, bgEnd = 0xFF5C4300, surface = 0xFF1E1600,
            iconShape = IconShape.SQUIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "👑", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Argentina • الأرجنتين",
            primary = 0xFF6CB4EE, secondary = 0xFFFFFFFF,
            bgStart = 0xFF061A2E, bgEnd = 0xFF2F6FA8, surface = 0xFF0C2C4A,
            iconShape = IconShape.CIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Messi • ميسي",
            primary = 0xFF75AADB, secondary = 0xFFFFD34E,
            bgStart = 0xFF06182B, bgEnd = 0xFF2B5E94, surface = 0xFF0B2A47,
            iconShape = IconShape.CIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "10", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Ronaldo • رونالدو",
            primary = 0xFFE53935, secondary = 0xFF2E9E4F,
            bgStart = 0xFF1A0608, bgEnd = 0xFF7A1010, surface = 0xFF2B0C0E,
            iconShape = IconShape.SQUIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "7", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Brazil • البرازيل",
            primary = 0xFFFFD500, secondary = 0xFF1FA05B,
            bgStart = 0xFF04210F, bgEnd = 0xFF0B6B33, surface = 0xFF0B3A1C,
            iconShape = IconShape.ROUNDED, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Portugal • البرتغال",
            primary = 0xFFD32F2F, secondary = 0xFF1B8A3A,
            bgStart = 0xFF1C0507, bgEnd = 0xFF6B1010, surface = 0xFF2A0A0C,
            iconShape = IconShape.SQUIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "France • فرنسا",
            primary = 0xFF2F6BFF, secondary = 0xFFE53935,
            bgStart = 0xFF050B24, bgEnd = 0xFF12307A, surface = 0xFF0B1740,
            iconShape = IconShape.CIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Germany • ألمانيا",
            primary = 0xFFFFCE00, secondary = 0xFFDD0000,
            bgStart = 0xFF0A0A0A, bgEnd = 0xFF3A3A3A, surface = 0xFF1A1A1A,
            iconShape = IconShape.SQUARE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Spain • إسبانيا",
            primary = 0xFFE53935, secondary = 0xFFFFC400,
            bgStart = 0xFF1A0505, bgEnd = 0xFF7A1212, surface = 0xFF2B0A0A,
            iconShape = IconShape.ROUNDED, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Italy • إيطاليا",
            primary = 0xFF1E88E5, secondary = 0xFFFFFFFF,
            bgStart = 0xFF04122A, bgEnd = 0xFF0F4A9A, surface = 0xFF0A1F44,
            iconShape = IconShape.CIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Iraq • العراق",
            primary = 0xFF1FA05B, secondary = 0xFFFFFFFF,
            bgStart = 0xFF03160C, bgEnd = 0xFF0B5B2E, surface = 0xFF08301A,
            iconShape = IconShape.HEXAGON, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Saudi • السعودية",
            primary = 0xFF0B8F4D, secondary = 0xFFFFFFFF,
            bgStart = 0xFF021A0E, bgEnd = 0xFF0B6B38, surface = 0xFF06321C,
            iconShape = IconShape.SQUIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Egypt • مصر",
            primary = 0xFFD32F2F, secondary = 0xFFFFD54F,
            bgStart = 0xFF160404, bgEnd = 0xFF7A1010, surface = 0xFF2A0808,
            iconShape = IconShape.SQUIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Morocco • المغرب",
            primary = 0xFFD32F2F, secondary = 0xFF1B8A3A,
            bgStart = 0xFF180404, bgEnd = 0xFF6E1010, surface = 0xFF2B0909,
            iconShape = IconShape.CUT, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Red Devils • مانشستر يونايتد",
            primary = 0xFFDA291C, secondary = 0xFFFBE122,
            bgStart = 0xFF160303, bgEnd = 0xFF7C100A, surface = 0xFF2A0A08,
            iconShape = IconShape.SQUIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Reds • ليفربول",
            primary = 0xFFE31B23, secondary = 0xFFFFFFFF,
            bgStart = 0xFF170304, bgEnd = 0xFF840C10, surface = 0xFF2B0809,
            iconShape = IconShape.CIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Blues • تشيلسي",
            primary = 0xFF1E5BD8, secondary = 0xFFFFFFFF,
            bgStart = 0xFF040C26, bgEnd = 0xFF123C94, surface = 0xFF0A1A44,
            iconShape = IconShape.CIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Sky City • مانشستر سيتي",
            primary = 0xFF6CABDD, secondary = 0xFFFFFFFF,
            bgStart = 0xFF061826, bgEnd = 0xFF2D6A9A, surface = 0xFF0C2A40,
            iconShape = IconShape.ROUNDED, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Blaugrana • برشلونة",
            primary = 0xFFA50044, secondary = 0xFFFFC400,
            bgStart = 0xFF06143A, bgEnd = 0xFF6A0A3A, surface = 0xFF0A1E55,
            iconShape = IconShape.SQUIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "White Royal • ريال مدريد",
            primary = 0xFFEDEDED, secondary = 0xFFFFD54F,
            bgStart = 0xFF0B0B22, bgEnd = 0xFF3A3A8F, surface = 0xFF15153A,
            iconShape = IconShape.TEARDROP, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Black & White • يوفنتوس",
            primary = 0xFFFFFFFF, secondary = 0xFFB0B0B0,
            bgStart = 0xFF050505, bgEnd = 0xFF2B2B2B, surface = 0xFF141414,
            iconShape = IconShape.SQUARE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Rossoneri • ميلان",
            primary = 0xFFE5262B, secondary = 0xFFFFFFFF,
            bgStart = 0xFF0A0A0A, bgEnd = 0xFF7A0F12, surface = 0xFF1E1E1E,
            iconShape = IconShape.CUT, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Nerazzurri • إنتر ميلان",
            primary = 0xFF1A6BFF, secondary = 0xFFFFFFFF,
            bgStart = 0xFF050816, bgEnd = 0xFF0F2C7A, surface = 0xFF0A1030,
            iconShape = IconShape.CIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Bavarian Red • بايرن ميونخ",
            primary = 0xFFDC052D, secondary = 0xFFFFFFFF,
            bgStart = 0xFF16030A, bgEnd = 0xFF7A0A22, surface = 0xFF2A0812,
            iconShape = IconShape.SQUIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Paris • باريس سان جيرمان",
            primary = 0xFF1E3FA8, secondary = 0xFFE53935,
            bgStart = 0xFF040A24, bgEnd = 0xFF16318A, surface = 0xFF0A1544,
            iconShape = IconShape.CIRCLE, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Blue Crescent • الهلال",
            primary = 0xFF1E6BFF, secondary = 0xFFFFFFFF,
            bgStart = 0xFF030B22, bgEnd = 0xFF0B3A9A, surface = 0xFF081A48,
            iconShape = IconShape.HEXAGON, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        ),
        ThemeConfig(
            name = "Yellow Knights • النصر",
            primary = 0xFFFFD400, secondary = 0xFF1E3FA8,
            bgStart = 0xFF0B0A00, bgEnd = 0xFF7A6600, surface = 0xFF201B00,
            iconShape = IconShape.ROUNDED, wallpaper = WallpaperStyle.MESH,
            emblem = "⚽", dockStyle = DockStyle.FLOATING
        )
    )
}
