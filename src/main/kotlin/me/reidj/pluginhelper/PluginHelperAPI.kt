package me.reidj.pluginhelper

import me.reidj.pluginhelper.formatting.InfoLevel
import org.bukkit.Bukkit
import org.bukkit.event.Listener
import org.bukkit.plugin.Plugin

private lateinit var plugin: Plugin

object PluginHelperAPI {

    fun info(infoLevel: InfoLevel, string: String) = infoLevel.color + "i " + "§r" + string

    fun fine(string: String) = info(InfoLevel.FINE, string)

    fun error(string: String) = info(InfoLevel.ERROR, string)

    fun warn(string: String) = info(InfoLevel.WARN, string)

    fun events(listeners: Array<Listener>) {
        listeners.forEach { Bukkit.getPluginManager().registerEvents(it, plugin) }
    }
}