package me.reidj.pluginhelper.command

import org.bukkit.command.CommandSender
import org.bukkit.command.defaults.BukkitCommand
import org.bukkit.entity.Player

class BukkitCommandWrapper(
    cmd: String,
    private val commandExecutor: CommandExecutor,
    vararg aliases: String
) : BukkitCommand(
    cmd,
    "",
    "",
    aliases.toList()
) {

    override fun execute(commandSender: CommandSender, s: String, vararg strings: String): Boolean {
        val message = (if (commandSender is Player) commandSender else null)?.let { commandExecutor.execute(it, *strings) }
        if (message != null)
                commandSender.sendMessage(message)
        return true
    }
}