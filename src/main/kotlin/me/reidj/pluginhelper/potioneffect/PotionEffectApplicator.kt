package me.reidj.pluginhelper.potioneffect

import org.bukkit.entity.Player
import org.bukkit.potion.PotionEffectType

data class PotionEffectApplicator(
    val amplifier: Int = 1,
    val duration: Int = 2 * 20,
    val type: PotionEffectType = PotionEffectType.HEAL,
    val ambient: Boolean = true
) {
    constructor(init: PotionEffectApplicator.() -> Unit) : this() {
        this.init()
    }

    private fun makeEffect() = org.bukkit.potion.PotionEffect(type, duration, amplifier, ambient)

    fun applyTo(player: Player) {
        player.addPotionEffect(makeEffect())
    }
}
