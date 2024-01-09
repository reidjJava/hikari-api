package me.reidj.pluginhelper.command

import org.bukkit.command.CommandSender
import org.bukkit.command.defaults.BukkitCommand
import org.bukkit.entity.Player

class BukkitCommandWrapper(
    cmd: String,
    private val commandExecutor: CommandExecutor,
    aliases: Array<out String>
) : BukkitCommand(
    cmd,
    "",
    "",
    aliases.toList()
) {

    override fun execute(commandSender: CommandSender, s: String, strings: Array<out String>): Boolean {
        (if (commandSender is Player) commandSender else null)?.let { commandExecutor.execute(it, strings) }
        return true
    }
}