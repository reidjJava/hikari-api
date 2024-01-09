package me.reidj.pluginhelper.command

import org.bukkit.entity.Player

interface CommandExecutor {

    fun execute(player: Player, vararg args: String): String
}