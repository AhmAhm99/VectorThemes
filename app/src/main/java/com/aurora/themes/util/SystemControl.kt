package com.aurora.themes.util

import android.Manifest
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import com.aurora.themes.model.ThemeConfig
import org.json.JSONObject

/**
 * تحكم بإعدادات النظام نفسه.
 * - WRITE_SETTINGS: يُمنح من إعدادات الهاتف بضغطة (حجم الخط).
 * - WRITE_SECURE_SETTINGS: يُمنح مرة واحدة بأمر adb (الوضع الداكن، لون النظام، سرعة الحركات).
 */
object SystemControl {

    fun canWriteSettings(ctx: Context): Boolean = Settings.System.canWrite(ctx)

    fun canWriteSecure(ctx: Context): Boolean =
        ctx.checkSelfPermission(Manifest.permission.WRITE_SECURE_SETTINGS) == PackageManager.PERMISSION_GRANTED

    fun grantCommand(ctx: Context): String =
        "adb shell pm grant ${ctx.packageName} android.permission.WRITE_SECURE_SETTINGS"

    fun openWriteSettings(ctx: Context) {
        runCatching {
            ctx.startActivity(
                Intent(Settings.ACTION_MANAGE_WRITE_SETTINGS, Uri.parse("package:${ctx.packageName}"))
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        }
    }

    /** يفتح صفحة من إعدادات الهاتف (لا تحتاج أي صلاحية). */
    fun openSettings(ctx: Context, action: String) {
        runCatching {
            ctx.startActivity(Intent(action).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }
    }

    fun copy(ctx: Context, text: String) {
        val cm = ctx.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        cm.setPrimaryClip(ClipData.newPlainText("cmd", text))
    }

    fun setFontScale(ctx: Context, scale: Float): Boolean = runCatching {
        Settings.System.putFloat(ctx.contentResolver, Settings.System.FONT_SCALE, scale)
    }.getOrDefault(false)

    /** 1 = فاتح، 2 = داكن، 0 = تلقائي */
    fun setNightMode(ctx: Context, mode: Int): Boolean = runCatching {
        Settings.Secure.putInt(ctx.contentResolver, "ui_night_mode", mode)
    }.getOrDefault(false)

    fun setAnimationScale(ctx: Context, scale: Float): Boolean = runCatching {
        val cr = ctx.contentResolver
        Settings.Global.putFloat(cr, Settings.Global.WINDOW_ANIMATION_SCALE, scale)
        Settings.Global.putFloat(cr, Settings.Global.TRANSITION_ANIMATION_SCALE, scale)
        Settings.Global.putFloat(cr, Settings.Global.ANIMATOR_DURATION_SCALE, scale)
    }.getOrDefault(false)

    /** لون النظام (Material You) - أندرويد 12 فما فوق. بعض الشركات (سامسونج مثلا) قد تتجاهله. */
    fun setAccent(ctx: Context, argb: Long): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return false
        return runCatching {
            val hex = String.format("%06X", argb and 0xFFFFFF)
            val json = JSONObject().apply {
                put("android.theme.customization.system_palette", hex)
                put("android.theme.customization.accent_color", hex)
                put("android.theme.customization.color_source", "preset")
                put("_applied_timestamp", System.currentTimeMillis())
            }
            Settings.Secure.putString(ctx.contentResolver, "theme_customization_overlay_packages", json.toString())
        }.getOrDefault(false)
    }

    /** يطبق الثيم الحالي على النظام. يرجع عدد العناصر التي نجحت من 5. */
    suspend fun applyAll(ctx: Context, c: ThemeConfig): Int {
        var ok = 0
        if (WallpaperUtil.apply(ctx, c)) ok++
        if (setFontScale(ctx, c.fontScale)) ok++
        if (setNightMode(ctx, if (c.darkMode) 2 else 1)) ok++
        if (setAccent(ctx, c.primary)) ok++
        if (setAnimationScale(ctx, 1f / c.animSpeed)) ok++
        return ok
    }

    /** يعيد إعدادات النظام للوضع الطبيعي. */
    fun resetAll(ctx: Context) {
        setFontScale(ctx, 1f)
        setNightMode(ctx, 0)
        setAnimationScale(ctx, 1f)
        runCatching {
            Settings.Secure.putString(ctx.contentResolver, "theme_customization_overlay_packages", "{}")
        }
    }
}
