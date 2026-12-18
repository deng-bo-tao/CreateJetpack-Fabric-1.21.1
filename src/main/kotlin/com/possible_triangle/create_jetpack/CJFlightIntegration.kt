package com.possible_triangle.create_jetpack

import com.possible_triangle.flightlib.api.IFlightApi
import com.possible_triangle.flightlib.api.IJetpack
import net.minecraft.world.item.ItemStack

/**
 * FlightLib 4.0.36's Fabric source caster tests the provider value itself
 * against IJetpack. Equipment providers supply ItemStacks, so that check can
 * never succeed. Register the correct ItemStack -> item cast here.
 */
object CJFlightIntegration {
    private var registered = false

    @Synchronized
    fun ensureRegistered() {
        if (registered) return
        IFlightApi.INSTANCE.addSourceCaster { value ->
            val jetpack = (value as? ItemStack)?.item as? IJetpack
            if (jetpack == null) {
                emptyList()
            } else {
                listOf({ jetpack })
            }
        }
        registered = true
    }
}
