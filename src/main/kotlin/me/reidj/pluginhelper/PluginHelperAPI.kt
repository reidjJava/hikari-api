package me.reidj.pluginhelper

import me.reidj.pluginhelper.formatting.InfoLevel
import org.bukkit.Bukkit
import org.bukkit.event.Listener
import org.bukkit.plugin.Plugin
import org.bukkit.plugin.java.JavaPlugin

lateinit var plugin: Plugin

class PluginHelperAPI : JavaPlugin() {

    companion object {
        @JvmStatic
        fun info(infoLevel: InfoLevel, string: String) = infoLevel.color + "i " + "§r" + string

        @JvmStatic
        fun fine(string: String) = info(InfoLevel.FINE, string)

        @JvmStatic
        fun error(string: String) = info(InfoLevel.ERROR, string)

        @JvmStatic
        fun warn(string: String) = info(InfoLevel.WARN, string)

        @JvmStatic
        fun events(vararg listeners: Listener) {
            listeners.forEach { Bukkit.getPluginManager().registerEvents(it, plugin) }
        }
    }

    override fun onEnable() {
    }
}