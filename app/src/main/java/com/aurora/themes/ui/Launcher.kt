package com.aurora.themes.ui

import android.content.Context
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.Image
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aurora.themes.R
import com.aurora.themes.data.AppInfo
import com.aurora.themes.data.AppsRepo
import com.aurora.themes.model.ClockStyle
import com.aurora.themes.model.DockStyle
import com.aurora.themes.model.IconTint
import com.aurora.themes.model.ThemeConfig
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** أيقونة تطبيق واحدة: شكل + لون + خلفية + اسم + حركة ضغط. */
@Composable
fun AppIcon(
    app: AppInfo,
    cfg: ThemeConfig,
    showLabel: Boolean = cfg.showLabels,
    onClick: () -> Unit
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.86f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium * cfg.animSpeed),
        label = "press"
    )
    val shape = cfg.iconShape.toShape()
    val size = cfg.iconSizeDp.dp
    val filter = when (cfg.iconTint) {
        IconTint.NONE -> null
        IconTint.ACCENT -> ColorFilter.tint(cfg.primary.c(), androidx.compose.ui.graphics.BlendMode.SrcIn)
        IconTint.MONO -> ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0f) })
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .clickable(interactionSource = interaction, indication = null, onClick = onClick)
            .padding(4.dp)
    ) {
        Box(
            Modifier
                .size(size)
                .shadow((cfg.shadow * 12).dp, shape, clip = false,
                    ambientColor = cfg.primary.c(), spotColor = cfg.primary.c())
                .clip(shape)
                .then(
                    if (cfg.iconPlate) Modifier.background(
                        Brush.linearGradient(
                            listOf(cfg.surface.c().copy(alpha = 0.95f), cfg.surface.c().copy(alpha = 0.7f))
                        )
                    ) else Modifier
                )
                .then(
                    if (cfg.glassBorder) Modifier.border(1.dp, Color.White.copy(alpha = 0.18f), shape) else Modifier
                ),
            contentAlignment = Alignment.Center
        ) {
            Image(
                bitmap = app.icon,
                contentDescription = app.label,
                colorFilter = filter,
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(size * if (cfg.iconPlate) 0.72f else 1f)
            )
        }
        if (showLabel) {
            Text(
                app.label,
                color = cfg.textColor.c(),
                fontSize = (cfg.labelSizeSp * cfg.fontScale).sp,
                fontFamily = cfg.font.family(),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp).size(width = size + 16.dp, height = 18.dp)
            )
        }
    }
}

@Composable
private fun glassModifier(cfg: ThemeConfig, radius: Int = 28): Modifier {
    val shape = RoundedCornerShape(radius.dp)
    return Modifier
        .clip(shape)
        .background(cfg.surface.c().copy(alpha = cfg.glassAlpha))
        .then(if (cfg.glassBorder) Modifier.border(1.dp, Color.White.copy(alpha = 0.2f), shape) else Modifier)
}

@Composable
fun ClockBlock(cfg: ThemeConfig) {
    if (cfg.clockStyle == ClockStyle.HIDDEN) return
    val now by produceState(Date()) {
        while (true) { value = Date(); delay(15_000) }
    }
    val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(now)
    val date = SimpleDateFormat("EEEE d MMMM", Locale.getDefault()).format(now)
    val big = cfg.clockStyle == ClockStyle.BIG
    Column(Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = if (big) 12.dp else 4.dp)) {
        if (big) {
            Text(
                time,
                style = MaterialTheme.typography.displayLarge.copy(
                    brush = Brush.linearGradient(listOf(cfg.textColor.c(), cfg.secondary.c())),
                    fontFamily = cfg.font.family(),
                    fontSize = (64 * cfg.fontScale).sp
                )
            )
        } else {
            Text(
                time,
                color = cfg.textColor.c(),
                fontFamily = cfg.font.family(),
                fontSize = (32 * cfg.fontScale).sp
            )
        }
        Text(
            date,
            color = cfg.textColor.c().copy(alpha = 0.75f),
            fontFamily = cfg.font.family(),
            fontSize = (15 * cfg.fontScale).sp
        )
    }
}

@Composable
fun SearchPill(cfg: ThemeConfig, onClick: () -> Unit) {
    Row(
        glassModifier(cfg, 26)
            .fillMaxWidth()
            .height(52.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Filled.Search, null, tint = cfg.textColor.c().copy(alpha = 0.8f))
        Spacer(Modifier.size(10.dp))
        Text(
            stringResource(R.string.search_apps),
            color = cfg.textColor.c().copy(alpha = 0.7f),
            fontFamily = cfg.font.family(),
            fontSize = (15 * cfg.fontScale).sp
        )
    }
}

@Composable
fun Dock(cfg: ThemeConfig, apps: List<AppInfo>, context: Context) {
    if (cfg.dockStyle == DockStyle.NONE || apps.isEmpty()) return
    val floating = cfg.dockStyle == DockStyle.FLOATING
    val base = if (cfg.dockStyle == DockStyle.SOLID)
        Modifier.clip(RoundedCornerShape((cfg.cornerPercent).dp + 12.dp)).background(cfg.surface.c())
    else glassModifier(cfg, cfg.cornerPercent + 12)
    Row(
        base
            .padding(horizontal = if (floating) 28.dp else 12.dp, vertical = 8.dp)
            .fillMaxWidth(if (floating) 0.92f else 1f),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        apps.forEach { AppIcon(it, cfg, showLabel = false) { AppsRepo.launch(context, it.packageName) } }
    }
}

enum class Screen { HOME, DRAWER, STUDIO }

/**
 * محتوى الشاشة الرئيسية. يتكيف مع الارتفاع المتاح ليُستخدم كمعاينة حية داخل الاستوديو.
 */
@Composable
fun HomeContent(
    cfg: ThemeConfig,
    apps: List<AppInfo>,
    dockPackages: List<String>,
    interactive: Boolean,
    onOpenDrawer: () -> Unit,
    onOpenStudio: () -> Unit
) {
    val context = LocalContext.current
    val dock = remember(apps, dockPackages, cfg.dockApps) {
        val chosen = dockPackages.mapNotNull { p -> apps.firstOrNull { it.packageName == p } }
        (if (chosen.isEmpty()) apps.take(cfg.dockApps) else chosen).take(cfg.dockApps)
    }
    val dockPkgs = dock.map { it.packageName }.toSet()

    Column(
        Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .pointerInput(interactive) {
                if (interactive) {
                    detectVerticalDragGestures { _, drag -> if (drag < -24f) onOpenDrawer() }
                }
            }
            .pointerInput(interactive) {
                if (interactive) detectTapGestures(onLongPress = { onOpenStudio() })
            }
    ) {
        ClockBlock(cfg)
        if (cfg.showSearch) {
            Box(Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                SearchPill(cfg) { if (interactive) onOpenDrawer() }
            }
        }
        // شاشات رئيسية متعددة بالسحب الجانبي
        val perPage = (cfg.columns * cfg.rows).coerceAtLeast(1)
        val pages = remember(apps, dockPkgs, perPage) {
            apps.filter { it.packageName !in dockPkgs }.chunked(perPage).ifEmpty { listOf(emptyList()) }
        }
        val pagerState = rememberPagerState(pageCount = { pages.size })
        HorizontalPager(
            state = pagerState,
            userScrollEnabled = interactive,
            modifier = Modifier.weight(1f).fillMaxWidth()
        ) { page ->
            Column(
                Modifier.fillMaxSize().padding(horizontal = 8.dp).clip(RoundedCornerShape(0.dp)),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                pages[page].chunked(cfg.columns).forEach { rowApps ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        rowApps.forEach { app ->
                            AppIcon(app, cfg) { if (interactive) AppsRepo.launch(context, app.packageName) }
                        }
                        repeat(cfg.columns - rowApps.size) { Spacer(Modifier.size(cfg.iconSizeDp.dp + 8.dp)) }
                    }
                }
            }
        }
        if (pages.size > 1) {
            Row(
                Modifier.fillMaxWidth().padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                repeat(pages.size.coerceAtMost(8)) { i ->
                    val on = i == pagerState.currentPage
                    Box(
                        Modifier.padding(3.dp)
                            .size(if (on) 8.dp else 6.dp)
                            .clip(RoundedCornerShape(50))
                            .background(if (on) cfg.primary.c() else Color.White.copy(alpha = 0.4f))
                    )
                }
            }
        }
        Box(Modifier.fillMaxWidth().padding(bottom = 8.dp), contentAlignment = Alignment.Center) {
            Dock(cfg, dock, context)
        }
    }
}

/** قائمة كل التطبيقات مع بحث فوري. */
@Composable
fun DrawerContent(cfg: ThemeConfig, apps: List<AppInfo>, onClose: () -> Unit) {
    val context = LocalContext.current
    var query by remember { mutableStateOf("") }
    val filtered = remember(apps, query) {
        if (query.isBlank()) apps else apps.filter { it.label.contains(query, ignoreCase = true) }
    }
    Column(
        Modifier
            .fillMaxSize()
            .background(cfg.bgStart.c().copy(alpha = 0.88f))
            .statusBarsPadding()
            .navigationBarsPadding()
            .pointerInput(Unit) {
                detectVerticalDragGestures { _, drag -> if (drag > 40f && query.isEmpty()) onClose() }
            }
    ) {
        TextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text(stringResource(R.string.search_apps)) },
            leadingIcon = { Icon(Icons.Filled.Search, null) },
            singleLine = true,
            shape = RoundedCornerShape(26.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = cfg.surface.c().copy(alpha = cfg.glassAlpha),
                unfocusedContainerColor = cfg.surface.c().copy(alpha = cfg.glassAlpha),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedTextColor = cfg.textColor.c(),
                unfocusedTextColor = cfg.textColor.c(),
                focusedPlaceholderColor = cfg.textColor.c().copy(alpha = 0.6f),
                unfocusedPlaceholderColor = cfg.textColor.c().copy(alpha = 0.6f),
                focusedLeadingIconColor = cfg.textColor.c(),
                unfocusedLeadingIconColor = cfg.textColor.c()
            ),
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(cfg.drawerColumns),
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            items(filtered, key = { it.packageName }) { app ->
                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    AppIcon(app, cfg) { AppsRepo.launch(context, app.packageName); onClose() }
                }
            }
        }
    }
}
