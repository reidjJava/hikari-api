package me.reidj.pluginhelper.config

import me.reidj.pluginhelper.plugin
import org.bukkit.configuration.ConfigurationSection
import org.bukkit.entity.Player

object MessageConfigurationManager {

    private lateinit var messages: ConfigurationSection

    @JvmStatic
    fun message(path: String) {
        messages = plugin.config.getConfigurationSection(path)
    }

    @JvmStatic
    fun find(path: String): String = messages.getString(path)

    @JvmStatic
    fun send(path: String, player: Player) {
        player.sendMessage(find(path))
    }

    @JvmStatic
    fun modify(path: String, vararg modify: Any): String {
        return String.format(find(path), *modify)
    }
}