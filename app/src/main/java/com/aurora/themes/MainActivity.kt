package com.aurora.themes

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.unit.dp
import com.aurora.themes.data.AppInfo
import com.aurora.themes.data.AppsRepo
import com.aurora.themes.data.ThemeViewModel
import com.aurora.themes.ui.AuroraTheme
import com.aurora.themes.ui.DrawerContent
import com.aurora.themes.ui.HomeContent
import com.aurora.themes.ui.Screen
import com.aurora.themes.ui.StudioPanel
import com.aurora.themes.ui.drawWallpaper

class MainActivity : ComponentActivity() {

    private val vm: ThemeViewModel by viewModels()
    private var screenState = mutableStateOf(Screen.HOME)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val cfg = vm.config
            var screen by screenState
            val apps by produceState(emptyList<AppInfo>()) { value = AppsRepo.load(applicationContext) }

            AuroraTheme(cfg) {
                Box(Modifier.fillMaxSize().drawBehind { drawWallpaper(cfg) }) {

                    // الشاشة الرئيسية (تتقلص كمعاينة حية داخل الاستوديو)
                    val studio = screen == Screen.STUDIO
                    Column(Modifier.fillMaxSize()) {
                        Box(
                            if (studio) Modifier.fillMaxWidth().fillMaxHeight(0.40f).clip(RoundedCornerShape(0.dp))
                            else Modifier.fillMaxSize()
                        ) {
                            HomeContent(
                                cfg = cfg,
                                apps = apps,
                                dockPackages = vm.dockPackages,
                                interactive = !studio,
                                onOpenDrawer = { screen = Screen.DRAWER },
                                onOpenStudio = { screen = Screen.STUDIO }
                            )
                        }
                        if (studio) {
                            AnimatedVisibility(
                                visible = true,
                                enter = slideInVertically(tween((300 / cfg.animSpeed).toInt())) { it } + fadeIn(),
                                exit = slideOutVertically { it } + fadeOut(),
                                modifier = Modifier.weight(1f)
                            ) {
                                StudioPanel(
                                    vm = vm,
                                    apps = apps,
                                    onClose = { screen = Screen.HOME },
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }
                    }

                    // قائمة التطبيقات
                    AnimatedVisibility(
                        visible = screen == Screen.DRAWER,
                        enter = slideInVertically(tween((350 / cfg.animSpeed).toInt())) { it / 2 } + fadeIn(),
                        exit = slideOutVertically(tween((250 / cfg.animSpeed).toInt())) { it / 2 } + fadeOut()
                    ) {
                        DrawerContent(cfg, apps) { screen = Screen.HOME }
                    }
                }

                BackHandler(enabled = screen != Screen.HOME) { screen = Screen.HOME }
            }
        }
    }

    /** زر Home أثناء فتح اللانشر يرجعنا للشاشة الرئيسية. */
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        if (intent.action == Intent.ACTION_MAIN && intent.hasCategory(Intent.CATEGORY_HOME)) {
            screenState.value = Screen.HOME
        }
    }
}
