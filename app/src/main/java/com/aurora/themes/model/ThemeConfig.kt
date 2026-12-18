package com.aurora.themes.model

import androidx.annotation.StringRes
import com.aurora.themes.R
import org.json.JSONObject

enum class IconShape(@StringRes val label: Int) {
    CIRCLE(R.string.shape_circle),
    SQUIRCLE(R.string.shape_squircle),
    ROUNDED(R.string.shape_rounded),
    SQUARE(R.string.shape_square),
    TEARDROP(R.string.shape_teardrop),
    HEXAGON(R.string.shape_hexagon),
    CUT(R.string.shape_cut),
    LEAF(R.string.shape_leaf)
}

enum class IconTint(@StringRes val label: Int) {
    NONE(R.string.tint_none),
    ACCENT(R.string.tint_accent),
    MONO(R.string.tint_mono)
}

enum class FontChoice(@StringRes val label: Int) {
    DEFAULT(R.string.font_default),
    SERIF(R.string.font_serif),
    MONO(R.string.font_mono),
    CURSIVE(R.string.font_cursive)
}

enum class WallpaperStyle(@StringRes val label: Int) {
    GRADIENT(R.string.wp_gradient),
    RADIAL(R.string.wp_radial),
    MESH(R.string.wp_mesh),
    SOLID(R.string.wp_solid)
}

enum class ClockStyle(@StringRes val label: Int) {
    BIG(R.string.clock_big),
    MINIMAL(R.string.clock_minimal),
    HIDDEN(R.string.clock_hidden)
}

enum class DockStyle(@StringRes val label: Int) {
    GLASS(R.string.dock_glass),
    SOLID(R.string.dock_solid),
    FLOATING(R.string.dock_floating),
    NONE(R.string.dock_none)
}

/**
 * كل إعدادات الثيم في كائن واحد غير قابل للتغيير.
 * الألوان مخزنة كـ ARGB داخل Long.
 */
data class ThemeConfig(
    val name: String = "Victor • فيكتور",

    // الألوان
    val darkMode: Boolean = true,
    val primary: Long = 0xFF8F6BFF,
    val secondary: Long = 0xFF35E0C2,
    val bgStart: Long = 0xFF0E0B1F,
    val bgEnd: Long = 0xFF2A1B6B,
    val textColor: Long = 0xFFFFFFFF,
    val surface: Long = 0xFF1B1536,

    // الأيقونات
    val iconShape: IconShape = IconShape.SQUIRCLE,
    val iconSizeDp: Int = 56,
    val iconTint: IconTint = IconTint.NONE,
    val iconPlate: Boolean = true,
    val showLabels: Boolean = true,
    val labelSizeSp: Int = 11,

    // التخطيط
    val columns: Int = 4,
    val rows: Int = 5,
    val drawerColumns: Int = 4,
    val dockStyle: DockStyle = DockStyle.GLASS,
    val dockApps: Int = 4,
    val showSearch: Boolean = true,
    val clockStyle: ClockStyle = ClockStyle.BIG,
    val cornerPercent: Int = 30,

    // الخلفية
    val wallpaper: WallpaperStyle = WallpaperStyle.MESH,
    val emblem: String = "",

    // الخط
    val font: FontChoice = FontChoice.DEFAULT,
    val fontScale: Float = 1f,

    // التأثيرات
    val glassAlpha: Float = 0.55f,
    val shadow: Float = 0.5f,
    val animSpeed: Float = 1f,
    val glassBorder: Boolean = true
) {
    fun toJson(): String = JSONObject().apply {
        put("name", name)
        put("darkMode", darkMode)
        put("primary", primary)
        put("secondary", secondary)
        put("bgStart", bgStart)
        put("bgEnd", bgEnd)
        put("textColor", textColor)
        put("surface", surface)
        put("iconShape", iconShape.name)
        put("iconSizeDp", iconSizeDp)
        put("iconTint", iconTint.name)
        put("iconPlate", iconPlate)
        put("showLabels", showLabels)
        put("labelSizeSp", labelSizeSp)
        put("columns", columns)
        put("rows", rows)
        put("drawerColumns", drawerColumns)
        put("dockStyle", dockStyle.name)
        put("dockApps", dockApps)
        put("showSearch", showSearch)
        put("clockStyle", clockStyle.name)
        put("cornerPercent", cornerPercent)
        put("wallpaper", wallpaper.name)
        put("emblem", emblem)
        put("font", font.name)
        put("fontScale", fontScale.toDouble())
        put("glassAlpha", glassAlpha.toDouble())
        put("shadow", shadow.toDouble())
        put("animSpeed", animSpeed.toDouble())
        put("glassBorder", glassBorder)
    }.toString()

    companion object {
        private inline fun <reified E : Enum<E>> JSONObject.enumOr(key: String, def: E): E =
            runCatching { enumValueOf<E>(getString(key)) }.getOrDefault(def)

        /** يرجع null إذا كان النص ليس JSON صالحا. القيم الناقصة تأخذ الافتراضي. */
        fun fromJson(text: String): ThemeConfig? = runCatching {
            val j = JSONObject(text)
            val d = ThemeConfig()
            ThemeConfig(
                name = j.optString("name", d.name),
                darkMode = j.optBoolean("darkMode", d.darkMode),
                primary = j.optLong("primary", d.primary),
                secondary = j.optLong("secondary", d.secondary),
                bgStart = j.optLong("bgStart", d.bgStart),
                bgEnd = j.optLong("bgEnd", d.bgEnd),
                textColor = j.optLong("textColor", d.textColor),
                surface = j.optLong("surface", d.surface),
                iconShape = j.enumOr("iconShape", d.iconShape),
                iconSizeDp = j.optInt("iconSizeDp", d.iconSizeDp).coerceIn(36, 80),
                iconTint = j.enumOr("iconTint", d.iconTint),
                iconPlate = j.optBoolean("iconPlate", d.iconPlate),
                showLabels = j.optBoolean("showLabels", d.showLabels),
                labelSizeSp = j.optInt("labelSizeSp", d.labelSizeSp).coerceIn(8, 16),
                columns = j.optInt("columns", d.columns).coerceIn(3, 6),
                rows = j.optInt("rows", d.rows).coerceIn(3, 7),
                drawerColumns = j.optInt("drawerColumns", d.drawerColumns).coerceIn(3, 6),
                dockStyle = j.enumOr("dockStyle", d.dockStyle),
                dockApps = j.optInt("dockApps", d.dockApps).coerceIn(3, 6),
                showSearch = j.optBoolean("showSearch", d.showSearch),
                clockStyle = j.enumOr("clockStyle", d.clockStyle),
                cornerPercent = j.optInt("cornerPercent", d.cornerPercent).coerceIn(0, 50),
                wallpaper = j.enumOr("wallpaper", d.wallpaper),
                emblem = j.optString("emblem", d.emblem),
                font = j.enumOr("font", d.font),
                fontScale = j.optDouble("fontScale", d.fontScale.toDouble()).toFloat().coerceIn(0.8f, 1.4f),
                glassAlpha = j.optDouble("glassAlpha", d.glassAlpha.toDouble()).toFloat().coerceIn(0f, 1f),
                shadow = j.optDouble("shadow", d.shadow.toDouble()).toFloat().coerceIn(0f, 1f),
                animSpeed = j.optDouble("animSpeed", d.animSpeed.toDouble()).toFloat().coerceIn(0.5f, 2f),
                glassBorder = j.optBoolean("glassBorder", d.glassBorder)
            )
        }.getOrNull()
    }
}
