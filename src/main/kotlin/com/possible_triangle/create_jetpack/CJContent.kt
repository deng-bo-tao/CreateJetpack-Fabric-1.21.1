package com.possible_triangle.create_jetpack

import com.possible_triangle.create_jetpack.index.CJBlockEntities
import com.possible_triangle.create_jetpack.index.CJBlocks
import com.possible_triangle.create_jetpack.index.CJItems
import com.possible_triangle.create_jetpack.index.CJRecipeTypes
import com.simibubi.create.foundation.data.CreateRegistrate
import com.simibubi.create.foundation.item.ItemDescription
import com.simibubi.create.foundation.item.KineticStats
import com.simibubi.create.foundation.item.TooltipModifier
import com.simibubi.create.foundation.item.TooltipHelper
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.CreativeModeTab

object CJContent {
    val REGISTRATE: CreateRegistrate =
        CreateRegistrate
            .create(CJConstants.MOD_ID)
            .setTooltipModifierFactory {
                ItemDescription
                    .Modifier(it, TooltipHelper.Palette.STANDARD_CREATE)
                    .andThen(TooltipModifier.mapNull(KineticStats.create(it)))
            }

    @JvmStatic
    fun register() {
        REGISTRATE.addRawLang("key.categories.movement.jetpack", "Create Jetpack")

        CJItems.register()
        CJBlocks.register()
        CJBlockEntities.register()
        CJRecipeTypes.register()

        REGISTRATE.register()
    }
}
