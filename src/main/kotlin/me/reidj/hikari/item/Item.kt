package me.reidj.hikari.item

import org.bukkit.enchantments.Enchantment
import org.bukkit.inventory.ItemStack

data class Item(
    var id: Int = 0,
    var itemData: Byte = 0,
    var name: String = "",
    var itemLore: List<String> = arrayListOf(),
    var amount: Int = 1,
    val itemEnchantments: HashMap<Enchantment, Int> = hashMapOf()
) {
    constructor(init: Item.() -> Unit) : this() {
        this.init()
    }

    fun create() = ItemStack(id , amount).apply {
        data.data = itemData
        addUnsafeEnchantments(itemEnchantments)
        itemMeta = itemMeta.apply {
            displayName = name
            lore = itemLore
        }
    }
}
