package me.reidj.hikari

import me.reidj.hikari.formatting.InfoLevel
import net.minecraft.server.v1_6_R3.NBTTagCompound
import noppes.npcs.EntityNPCInterface
import org.bukkit.Bukkit
import org.bukkit.craftbukkit.v1_6_R3.entity.CraftLivingEntity
import org.bukkit.craftbukkit.v1_6_R3.inventory.CraftItemStack
import org.bukkit.entity.Entity
import org.bukkit.entity.LivingEntity
import org.bukkit.event.Listener
import org.bukkit.inventory.ItemStack
import org.bukkit.plugin.Plugin
import org.bukkit.plugin.java.JavaPlugin

lateinit var plugin: Plugin

class HikariAPI : JavaPlugin() {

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

        @JvmStatic
        fun configInt(path: String) = plugin.config.getInt(path)

        @JvmStatic
        fun configLong(path: String) = plugin.config.getLong(path)

        @JvmStatic
        fun configDouble(path: String) = plugin.config.getDouble(path)

        @JvmStatic
        fun ItemStack.nbt(key: String, value: String): ItemStack =
            CraftItemStack.asCraftMirror(CraftItemStack.asNMSCopy(this).apply {
                if (tag == null) tag = NBTTagCompound()
                tag.setString(key, value)
                setTag(tag)
            })
    }

    override fun onEnable() {
    }
}