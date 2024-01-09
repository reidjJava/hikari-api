package me.reidj.pluginhelper.potion

import org.bukkit.entity.Player
import org.bukkit.potion.PotionEffectType

data class PotionEffect(
    val amplifier: Int = 1,
    val duration: Int = 2 * 20,
    val type: PotionEffectType = PotionEffectType.HEAL,
    val ambient: Boolean = true
) {
    constructor(init: PotionEffect.() -> Unit) : this() {
        this.init()
    }

    private fun makeEffect() = org.bukkit.potion.PotionEffect(type, duration, amplifier, ambient)

    fun applyTo(player: Player) {
        player.addPotionEffect(makeEffect())
    }
}
