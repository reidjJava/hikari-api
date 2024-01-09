package me.reidj.pluginhelper.scheduler

import org.bukkit.Bukkit

class Cycle(interval: Long, private val iterations: Int, private val task: Task) : Runnable {

    private var activeTask = -1
    private var ticks = 0
    private var id: Int = TaskScheduler.repeat(interval, this)

    override fun run() {
        val cache = activeTask
        activeTask = id
        task.execute(ticks++)
        if (iterations in 0..<ticks)
            Bukkit.getScheduler().cancelTask(id)
        activeTask = cache
    }

    companion object {
        @JvmStatic
        fun run(interval: Long, iterations: Int, task: Task) {
            Cycle(interval, iterations, task)
        }
    }
}