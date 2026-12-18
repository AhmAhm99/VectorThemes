package com.aurora.themes.data

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.aurora.themes.model.ThemeConfig
import org.json.JSONArray

/** يحمل الثيم الحالي والثيمات المحفوظة ويحفظها تلقائيا مع كل تغيير. */
class ThemeViewModel(app: Application) : AndroidViewModel(app) {

    private val prefs = app.getSharedPreferences("aurora_theme", Context.MODE_PRIVATE)

    var config by mutableStateOf(
        prefs.getString(KEY_CURRENT, null)?.let { ThemeConfig.fromJson(it) } ?: ThemeConfig()
    )
        private set

    val saved = mutableStateListOf<ThemeConfig>().also { list ->
        runCatching {
            val arr = JSONArray(prefs.getString(KEY_SAVED, "[]"))
            for (i in 0 until arr.length()) ThemeConfig.fromJson(arr.getString(i))?.let(list::add)
        }
    }

    /** ترتيب تطبيقات الشريط السفلي (أسماء الحزم). */
    var dockPackages by mutableStateOf(
        prefs.getString(KEY_DOCK, "")?.split(",")?.filter { it.isNotBlank() } ?: emptyList()
    )
        private set

    fun update(transform: (ThemeConfig) -> ThemeConfig) {
        config = transform(config)
        prefs.edit().putString(KEY_CURRENT, config.toJson()).apply()
    }

    fun apply(theme: ThemeConfig) = update { theme }

    fun resetToDefault() = apply(ThemeConfig())

    fun saveCurrent() {
        val idx = saved.indexOfFirst { it.name == config.name }
        if (idx >= 0) saved[idx] = config else saved.add(config)
        persistSaved()
    }

    fun delete(theme: ThemeConfig) {
        saved.remove(theme)
        persistSaved()
    }

    fun toggleDock(pkg: String, max: Int) {
        val list = dockPackages.toMutableList()
        if (!list.remove(pkg) && list.size < max) list.add(pkg)
        dockPackages = list
        prefs.edit().putString(KEY_DOCK, list.joinToString(",")).apply()
    }

    private fun persistSaved() {
        val arr = JSONArray()
        saved.forEach { arr.put(it.toJson()) }
        prefs.edit().putString(KEY_SAVED, arr.toString()).apply()
    }

    private companion object {
        const val KEY_CURRENT = "current"
        const val KEY_SAVED = "saved"
        const val KEY_DOCK = "dock"
    }
}
