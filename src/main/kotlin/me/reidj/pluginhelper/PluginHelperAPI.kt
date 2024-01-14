package me.reidj.pluginhelper

import me.reidj.pluginhelper.formatting.InfoLevel
import noppes.npcs.EntityNPCInterface
import org.bukkit.Bukkit
import org.bukkit.craftbukkit.v1_6_R3.entity.CraftLivingEntity
import org.bukkit.entity.Entity
import org.bukkit.entity.LivingEntity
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

        @JvmStatic
        fun getNPCFromEntity(entity: Entity): EntityNPCInterface? {
            if (entity !is LivingEntity) return null
            val nmsEntity = CraftLivingEntity::class.java.getMethod("getHandle").invoke(entity)
            if (nmsEntity is EntityNPCInterface) {
                return nmsEntity
            }
            return null
        }
    }

    override fun onEnable() {
    }
}