package me.reidj.pluginhelper.command

import org.bukkit.Bukkit
import org.bukkit.craftbukkit.v1_6_R3.CraftServer

object CommandManager {

    fun regCommand(commandExecutor: CommandExecutor, command: String, aliases: Array<String>) {
        (Bukkit.getServer() as CraftServer).commandMap.register(command, BukkitCommandWrapper(command, commandExecutor, aliases))
    }
}