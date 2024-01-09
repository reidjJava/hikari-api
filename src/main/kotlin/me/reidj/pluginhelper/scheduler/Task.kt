package me.reidj.pluginhelper.scheduler

interface Task {

    fun execute(tickId: Int)
}