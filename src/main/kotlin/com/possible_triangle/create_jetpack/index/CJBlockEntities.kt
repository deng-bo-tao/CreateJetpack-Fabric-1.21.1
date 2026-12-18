package com.possible_triangle.create_jetpack.index

import com.possible_triangle.create_jetpack.CJContent.REGISTRATE
import com.simibubi.create.content.equipment.armor.BacktankBlockEntity
import com.simibubi.create.content.equipment.armor.BacktankRenderer
import com.tterrag.registrate.builders.BlockEntityBuilder
import com.tterrag.registrate.util.nullness.NonNullFunction

object CJBlockEntities {
    val JETPACK_BLOCK_ENTITY =
        REGISTRATE
            .blockEntity("jetpack", BlockEntityBuilder.BlockEntityFactory(::BacktankBlockEntity))
            .validBlocks(CJBlocks.JETPACK, CJBlocks.NETHERITE_JETPACK)
            .renderer { NonNullFunction { BacktankRenderer(it) } }
            .register()

    internal fun register() {
        // Load this class
    }
}
