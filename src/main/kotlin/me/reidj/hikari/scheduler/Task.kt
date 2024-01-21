package me.reidj.hikari.scheduler

interface Task {

    fun execute(tickId: Int)
}