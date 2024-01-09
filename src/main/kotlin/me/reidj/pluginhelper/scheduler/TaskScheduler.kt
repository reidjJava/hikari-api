package me.reidj.pluginhelper.scheduler

import me.reidj.pluginhelper.plugin
import org.bukkit.Bukkit

object TaskScheduler {

    fun repeat(ticks: Long, task: Runnable) = Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, task, ticks, ticks)

    fun postpone(ticks: Long, task: Runnable) = Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, task, ticks)
}