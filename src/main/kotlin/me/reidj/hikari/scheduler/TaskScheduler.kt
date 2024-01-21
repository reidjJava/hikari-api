package me.reidj.hikari.scheduler

import me.reidj.hikari.plugin
import org.bukkit.Bukkit

object TaskScheduler {

    @JvmStatic
    fun repeat(ticks: Long, task: Runnable) = Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, task, ticks, ticks)

    @JvmStatic
    fun postpone(ticks: Long, task: Runnable) = Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, task, ticks)
}