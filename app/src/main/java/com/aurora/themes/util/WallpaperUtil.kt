package com.aurora.themes.util

import android.app.WallpaperManager
import android.content.Context
import android.content.Intent
import android.provider.Settings
import com.aurora.themes.model.ThemeConfig
import com.aurora.themes.ui.renderWallpaper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object WallpaperUtil {
    /** يرسم خلفية الثيم بمقاس الشاشة ويعينها للشاشة الرئيسية والقفل. */
    suspend fun apply(context: Context, config: ThemeConfig): Boolean = withContext(Dispatchers.IO) {
        runCatching {
            val m = context.resources.displayMetrics
            val bmp = renderWallpaper(config, m.widthPixels, m.heightPixels)
            WallpaperManager.getInstance(context).setBitmap(
                bmp, null, true,
                WallpaperManager.FLAG_SYSTEM or WallpaperManager.FLAG_LOCK
            )
            true
        }.getOrDefault(false)
    }

    /** يفتح إعدادات اختيار الشاشة الرئيسية الافتراضية. */
    fun openDefaultLauncherSettings(context: Context) {
        runCatching {
            context.startActivity(
                Intent(Settings.ACTION_HOME_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        }
    }
}
