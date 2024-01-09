package me.reidj.pluginhelper.command

import org.bukkit.entity.Player

interface CommandExecutor {

    fun execute(player: Player, args: Array<out String>): String
}