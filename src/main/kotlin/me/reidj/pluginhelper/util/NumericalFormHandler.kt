package me.reidj.pluginhelper.util

object NumericalFormHandler {
    @JvmStatic
    fun plurals(one: String, two: String, five: String, n: Int): String {
        var number = n
        if (number < 0) {
            number = -number
        }
        return if (number % 10 == 1 && number % 100 != 11) {
            one
        } else if (number % 10 < 2 || number % 10 > 4 || (number % 100 in 10..19)) {
            five
        } else {
            two
        }
    }
}