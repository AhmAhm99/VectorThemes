package com.aurora.themes.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.widget.Toast
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.ui.graphics.toArgb
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.aurora.themes.R
import com.aurora.themes.data.AppInfo
import com.aurora.themes.data.ThemeViewModel
import com.aurora.themes.model.ClockStyle
import com.aurora.themes.model.DockStyle
import com.aurora.themes.model.FontChoice
import com.aurora.themes.model.IconShape
import com.aurora.themes.model.IconTint
import com.aurora.themes.model.Presets
import com.aurora.themes.model.ThemeConfig
import com.aurora.themes.model.WallpaperStyle
import com.aurora.themes.util.SystemControl
import com.aurora.themes.util.WallpaperUtil
import kotlinx.coroutines.launch

private enum class StudioTab(@StringRes val title: Int) {
    THEMES(R.string.tab_themes), COLORS(R.string.tab_colors), ICONS(R.string.tab_icons),
    LAYOUT(R.string.tab_layout), WALLPAPER(R.string.tab_wallpaper), SYSTEM(R.string.tab_system),
    TEXT(R.string.tab_text), EFFECTS(R.string.tab_effects), BACKUP(R.string.tab_backup)
}

/** لوحة التخصيص السفلية: كل تعديل ينعكس فورا على المعاينة الحية فوقها. */
@Composable
fun StudioPanel(vm: ThemeViewModel, apps: List<AppInfo>, onClose: () -> Unit, modifier: Modifier = Modifier) {
    val cfg = vm.config
    var tab by remember { mutableIntStateOf(0) }
    Column(
        modifier
            .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
            .background(cfg.surface.c().copy(alpha = 0.97f))
            .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
    ) {
        Row(Modifier.fillMaxWidth().padding(start = 20.dp, end = 8.dp, top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                cfg.name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onClose) {
                Icon(Icons.Filled.Close, stringResource(R.string.close), tint = MaterialTheme.colorScheme.onSurface)
            }
        }
        ScrollableTabRow(
            selectedTabIndex = tab,
            edgePadding = 8.dp,
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.primary,
            divider = {}
        ) {
            StudioTab.entries.forEachIndexed { i, t ->
                androidx.compose.material3.Tab(
                    selected = tab == i,
                    onClick = { tab = i },
                    text = { Text(stringResource(t.title)) }
                )
            }
        }
        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp).padding(bottom = 24.dp).navigationBarsPadding()
        ) {
            when (StudioTab.entries[tab]) {
                StudioTab.THEMES -> ThemesTab(vm)
                StudioTab.COLORS -> ColorsTab(vm)
                StudioTab.ICONS -> IconsTab(vm, apps)
                StudioTab.LAYOUT -> LayoutTab(vm, apps)
                StudioTab.WALLPAPER -> WallpaperTab(vm)
                StudioTab.SYSTEM -> SystemTab(vm)
                StudioTab.TEXT -> TextTab(vm)
                StudioTab.EFFECTS -> EffectsTab(vm)
                StudioTab.BACKUP -> BackupTab(vm)
            }
        }
    }
}

// ───────────────────────── تبويب الثيمات ─────────────────────────

@Composable
private fun ThemeSwatch(theme: ThemeConfig, selected: Boolean, onClick: () -> Unit, onDelete: (() -> Unit)? = null) {
    Column(
        Modifier.width(112.dp).clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            Modifier.size(112.dp, 150.dp)
                .clip(RoundedCornerShape(22.dp))
                .drawBehind { drawWallpaper(theme) }
                .border(
                    if (selected) 3.dp else 1.dp,
                    if (selected) theme.primary.c() else Color.White.copy(alpha = 0.2f),
                    RoundedCornerShape(22.dp)
                )
        ) {
            // أيقونات مصغرة تعكس شكل الثيم
            Column(Modifier.align(Alignment.Center), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(3) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        repeat(3) { n ->
                            Box(
                                Modifier.size(22.dp)
                                    .clip(theme.iconShape.toShape())
                                    .background(if (n == 1) theme.primary.c() else theme.secondary.c().copy(alpha = 0.85f))
                            )
                        }
                    }
                }
            }
            if (onDelete != null) {
                IconButton(onClick = onDelete, modifier = Modifier.align(Alignment.TopEnd).size(32.dp)) {
                    Icon(Icons.Filled.Delete, stringResource(R.string.delete), tint = theme.textColor.c())
                }
            }
        }
        Text(
            theme.name,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 2,
            modifier = Modifier.padding(top = 6.dp)
        )
    }
}

@Composable
private fun ThemesTab(vm: ThemeViewModel) {
    val ctx = LocalContext.current
    SectionTitle(stringResource(R.string.presets))
    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        items(Presets.all, key = { it.name }) { p ->
            ThemeSwatch(p, selected = vm.config.name == p.name, onClick = { vm.apply(p) })
        }
    }
    SectionTitle(stringResource(R.string.my_themes))
    if (vm.saved.isEmpty()) {
        Text(stringResource(R.string.no_saved), color = MaterialTheme.colorScheme.onSurfaceVariant)
    } else {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(vm.saved.toList(), key = { it.name }) { t ->
                ThemeSwatch(t, vm.config.name == t.name, { vm.apply(t) }, { vm.delete(t) })
            }
        }
    }
    SectionTitle(stringResource(R.string.name))
    OutlinedTextField(
        value = vm.config.name,
        onValueChange = { n -> vm.update { it.copy(name = n) } },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
    val savedMsg = stringResource(R.string.saved_ok)
    Row(Modifier.padding(top = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = { vm.saveCurrent(); Toast.makeText(ctx, savedMsg, Toast.LENGTH_SHORT).show() }) {
            Text(stringResource(R.string.save_theme))
        }
        OutlinedButton(onClick = { vm.resetToDefault() }) { Text(stringResource(R.string.reset)) }
    }
}

// ───────────────────────── الألوان ─────────────────────────

@Composable
private fun ColorsTab(vm: ThemeViewModel) {
    val ctx = LocalContext.current
    val c = vm.config
    SwitchRow(stringResource(R.string.dark_mode), c.darkMode) { v -> vm.update { it.copy(darkMode = v) } }
    ColorRow(stringResource(R.string.color_primary), c.primary) { v -> vm.update { it.copy(primary = v) } }
    ColorRow(stringResource(R.string.color_secondary), c.secondary) { v -> vm.update { it.copy(secondary = v) } }
    ColorRow(stringResource(R.string.color_bg_start), c.bgStart) { v -> vm.update { it.copy(bgStart = v) } }
    ColorRow(stringResource(R.string.color_bg_end), c.bgEnd) { v -> vm.update { it.copy(bgEnd = v) } }
    ColorRow(stringResource(R.string.color_surface), c.surface) { v -> vm.update { it.copy(surface = v) } }
    ColorRow(stringResource(R.string.color_text), c.textColor) { v -> vm.update { it.copy(textColor = v) } }

    val na = stringResource(R.string.import_system_na)
    OutlinedButton(
        onClick = {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val dark = c.darkMode
                val s = if (dark) androidx.compose.material3.dynamicDarkColorScheme(ctx)
                else androidx.compose.material3.dynamicLightColorScheme(ctx)
                fun Color.l(): Long = toArgb().toLong() and 0xFFFFFFFFL
                vm.update {
                    it.copy(
                        primary = s.primary.l(), secondary = s.tertiary.l(),
                        bgStart = s.background.l(), bgEnd = s.primaryContainer.l(),
                        surface = s.surfaceVariant.l(), textColor = s.onBackground.l()
                    )
                }
            } else Toast.makeText(ctx, na, Toast.LENGTH_SHORT).show()
        },
        modifier = Modifier.padding(top = 12.dp)
    ) { Text(stringResource(R.string.import_system)) }
}

// ───────────────────────── الأيقونات ─────────────────────────

@Composable
private fun IconsTab(vm: ThemeViewModel, apps: List<AppInfo>) {
    val c = vm.config
    SectionTitle(stringResource(R.string.icon_shape))
    ChipRow(IconShape.entries, c.iconShape, { stringResource(it.label) }) { v -> vm.update { it.copy(iconShape = v) } }
    SectionTitle(stringResource(R.string.icon_tint))
    ChipRow(IconTint.entries, c.iconTint, { stringResource(it.label) }) { v -> vm.update { it.copy(iconTint = v) } }
    SliderRow(stringResource(R.string.icon_size), c.iconSizeDp.toFloat(), 40f..76f, display = { "${it.toInt()} dp" }) { v ->
        vm.update { it.copy(iconSizeDp = v.toInt()) }
    }
    SwitchRow(stringResource(R.string.icon_plate), c.iconPlate) { v -> vm.update { it.copy(iconPlate = v) } }
    SwitchRow(stringResource(R.string.show_labels), c.showLabels) { v -> vm.update { it.copy(showLabels = v) } }
    SliderRow(stringResource(R.string.label_size), c.labelSizeSp.toFloat(), 9f..15f, steps = 5, display = { "${it.toInt()} sp" }) { v ->
        vm.update { it.copy(labelSizeSp = v.toInt()) }
    }
}

// ───────────────────────── التخطيط ─────────────────────────

@Composable
private fun LayoutTab(vm: ThemeViewModel, apps: List<AppInfo>) {
    val c = vm.config
    SliderRow(stringResource(R.string.columns), c.columns.toFloat(), 3f..6f, steps = 2) { v -> vm.update { it.copy(columns = v.toInt()) } }
    SliderRow(stringResource(R.string.rows), c.rows.toFloat(), 3f..7f, steps = 3) { v -> vm.update { it.copy(rows = v.toInt()) } }
    SliderRow(stringResource(R.string.drawer_columns), c.drawerColumns.toFloat(), 3f..6f, steps = 2) { v -> vm.update { it.copy(drawerColumns = v.toInt()) } }
    SliderRow(stringResource(R.string.dock_apps), c.dockApps.toFloat(), 3f..6f, steps = 2) { v -> vm.update { it.copy(dockApps = v.toInt()) } }
    SliderRow(stringResource(R.string.corner), c.cornerPercent.toFloat(), 0f..50f, display = { "${it.toInt()}" }) { v -> vm.update { it.copy(cornerPercent = v.toInt()) } }
    SectionTitle(stringResource(R.string.dock_style))
    ChipRow(DockStyle.entries, c.dockStyle, { stringResource(it.label) }) { v -> vm.update { it.copy(dockStyle = v) } }
    SectionTitle(stringResource(R.string.clock_style))
    ChipRow(ClockStyle.entries, c.clockStyle, { stringResource(it.label) }) { v -> vm.update { it.copy(clockStyle = v) } }
    SwitchRow(stringResource(R.string.show_search), c.showSearch) { v -> vm.update { it.copy(showSearch = v) } }

    // اختيار تطبيقات الشريط السفلي بالضغط على الأيقونة
    SectionTitle(stringResource(R.string.dock_apps))
    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        items(apps, key = { it.packageName }) { app ->
            val inDock = app.packageName in vm.dockPackages
            Box(
                Modifier.size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(
                        if (inDock) 3.dp else 1.dp,
                        if (inDock) MaterialTheme.colorScheme.primary else Color.White.copy(alpha = 0.2f),
                        RoundedCornerShape(16.dp)
                    )
                    .clickable { vm.toggleDock(app.packageName, c.dockApps) }
                    .padding(6.dp)
            ) {
                androidx.compose.foundation.Image(app.icon, app.label, Modifier.fillMaxSize())
            }
        }
    }
}

// ───────────────────────── الخلفية ─────────────────────────

@Composable
private fun WallpaperTab(vm: ThemeViewModel) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val ok = stringResource(R.string.wallpaper_applied)
    val fail = stringResource(R.string.wallpaper_failed)
    SectionTitle(stringResource(R.string.wallpaper_style))
    ChipRow(WallpaperStyle.entries, vm.config.wallpaper, { stringResource(it.label) }) { v -> vm.update { it.copy(wallpaper = v) } }
    ColorRow(stringResource(R.string.color_bg_start), vm.config.bgStart) { v -> vm.update { it.copy(bgStart = v) } }
    ColorRow(stringResource(R.string.color_bg_end), vm.config.bgEnd) { v -> vm.update { it.copy(bgEnd = v) } }
    Button(
        onClick = {
            scope.launch {
                val done = WallpaperUtil.apply(ctx, vm.config)
                Toast.makeText(ctx, if (done) ok else fail, Toast.LENGTH_SHORT).show()
            }
        },
        modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
    ) { Text(stringResource(R.string.apply_wallpaper)) }
    OutlinedButton(
        onClick = { WallpaperUtil.openDefaultLauncherSettings(ctx) },
        modifier = Modifier.fillMaxWidth()
    ) { Text(stringResource(R.string.set_default)) }
}

// ───────────────────────── الخطوط ─────────────────────────

@Composable
private fun TextTab(vm: ThemeViewModel) {
    val c = vm.config
    SectionTitle(stringResource(R.string.font))
    ChipRow(FontChoice.entries, c.font, { stringResource(it.label) }) { v -> vm.update { it.copy(font = v) } }
    SliderRow(stringResource(R.string.font_scale), c.fontScale, 0.8f..1.4f, display = { "%.0f%%".format(it * 100) }) { v ->
        vm.update { it.copy(fontScale = v) }
    }
    Text(
        "Victor — فيكتور 123",
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(top = 12.dp)
    )
}

// ───────────────────────── التأثيرات ─────────────────────────

@Composable
private fun EffectsTab(vm: ThemeViewModel) {
    val c = vm.config
    val pct: (Float) -> String = { "%.0f%%".format(it * 100) }
    SliderRow(stringResource(R.string.glass), c.glassAlpha, 0f..1f, display = pct) { v -> vm.update { it.copy(glassAlpha = v) } }
    SliderRow(stringResource(R.string.shadow), c.shadow, 0f..1f, display = pct) { v -> vm.update { it.copy(shadow = v) } }
    SliderRow(stringResource(R.string.anim_speed), c.animSpeed, 0.5f..2f, display = { "%.1fx".format(it) }) { v -> vm.update { it.copy(animSpeed = v) } }
    SwitchRow(stringResource(R.string.border), c.glassBorder) { v -> vm.update { it.copy(glassBorder = v) } }
}

// ───────────────────────── النسخ والمشاركة ─────────────────────────

@Composable
private fun BackupTab(vm: ThemeViewModel) {
    val ctx = LocalContext.current
    val imported = stringResource(R.string.imported)
    val invalid = stringResource(R.string.invalid_theme)
    Button(
        onClick = {
            val send = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, vm.config.toJson())
            }
            ctx.startActivity(Intent.createChooser(send, null).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        },
        modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
    ) { Text(stringResource(R.string.export_theme)) }
    OutlinedButton(
        onClick = {
            val cm = ctx.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val text = cm.primaryClip?.takeIf { it.itemCount > 0 }?.getItemAt(0)?.coerceToText(ctx)?.toString().orEmpty()
            val theme = ThemeConfig.fromJson(text)
            if (theme != null) { vm.apply(theme); Toast.makeText(ctx, imported, Toast.LENGTH_SHORT).show() }
            else Toast.makeText(ctx, invalid, Toast.LENGTH_SHORT).show()
        },
        modifier = Modifier.fillMaxWidth()
    ) { Text(stringResource(R.string.import_clipboard)) }
}

@Composable
private fun StatusRow(label: String, ok: Boolean) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurface)
        Text(
            if (ok) "✓ " + stringResource(R.string.sys_ok) else "✗ " + stringResource(R.string.sys_missing),
            color = if (ok) Color(0xFF4CAF50) else Color(0xFFE57373)
        )
    }
}

@Composable
private fun SystemTab(vm: ThemeViewModel) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var tick by remember { mutableIntStateOf(0) }
    val canWrite = remember(tick) { SystemControl.canWriteSettings(ctx) }
    val canSecure = remember(tick) { SystemControl.canWriteSecure(ctx) }
    val cmd = remember { SystemControl.grantCommand(ctx) }
    val appliedFmt = stringResource(R.string.sys_applied)
    val resetMsg = stringResource(R.string.sys_reset_done)

    Text(
        stringResource(R.string.sys_note),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(top = 8.dp)
    )
    SectionTitle(stringResource(R.string.tab_system))
    StatusRow(stringResource(R.string.sys_perm_write), canWrite)
    StatusRow(stringResource(R.string.sys_perm_secure), canSecure)

    if (!canWrite) {
        OutlinedButton(
            onClick = { SystemControl.openWriteSettings(ctx) },
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.sys_grant_write)) }
    }
    if (!canSecure) {
        Text(
            stringResource(R.string.sys_grant_secure),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(top = 10.dp)
        )
        Text(
            cmd,
            style = MaterialTheme.typography.bodySmall,
            fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(vertical = 6.dp)
        )
        OutlinedButton(
            onClick = { SystemControl.copy(ctx, cmd) },
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.sys_copy)) }
    }
    OutlinedButton(
        onClick = { tick++ },
        modifier = Modifier.fillMaxWidth()
    ) { Text(stringResource(R.string.sys_recheck)) }

    SectionTitle(stringResource(R.string.sys_manual_title))
    val wantMode = stringResource(if (vm.config.darkMode) R.string.sys_dark else R.string.sys_light)
    val wantFmt = stringResource(R.string.sys_want)
    Text(
        String.format(wantFmt, wantMode, (vm.config.fontScale * 100).toInt()),
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    OutlinedButton(
        onClick = { SystemControl.openSettings(ctx, android.provider.Settings.ACTION_DISPLAY_SETTINGS) },
        modifier = Modifier.fillMaxWidth()
    ) { Text(stringResource(R.string.sys_open_display)) }
    OutlinedButton(
        onClick = { SystemControl.openSettings(ctx, android.provider.Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS) },
        modifier = Modifier.fillMaxWidth()
    ) { Text(stringResource(R.string.sys_open_dev)) }
    OutlinedButton(
        onClick = { SystemControl.openSettings(ctx, android.content.Intent.ACTION_SET_WALLPAPER) },
        modifier = Modifier.fillMaxWidth()
    ) { Text(stringResource(R.string.sys_open_wp)) }

    Button(
        onClick = {
            scope.launch {
                val n = SystemControl.applyAll(ctx, vm.config)
                Toast.makeText(ctx, String.format(appliedFmt, n), Toast.LENGTH_LONG).show()
            }
        },
        modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
    ) { Text(stringResource(R.string.sys_apply_all)) }

    OutlinedButton(
        onClick = {
            SystemControl.resetAll(ctx)
            Toast.makeText(ctx, resetMsg, Toast.LENGTH_SHORT).show()
        },
        modifier = Modifier.fillMaxWidth()
    ) { Text(stringResource(R.string.sys_reset)) }
}
