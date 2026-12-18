package com.possible_triangle.create_jetpack.world.recipe

import com.mojang.serialization.MapCodec
import com.possible_triangle.create_jetpack.CJConstants
import com.possible_triangle.create_jetpack.index.CJRecipeTypes
import com.simibubi.create.content.equipment.armor.BacktankItem
import com.simibubi.create.content.kinetics.crafter.MechanicalCraftingRecipe
import net.minecraft.core.HolderLookup
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.crafting.CraftingBookCategory
import net.minecraft.world.item.crafting.CraftingInput
import net.minecraft.world.item.crafting.RecipeSerializer
import net.minecraft.world.item.crafting.ShapedRecipe
import net.minecraft.world.item.crafting.ShapedRecipePattern
import kotlin.math.min

class CopyComponentsMechanicalCraftingRecipe(
    group: String,
    category: CraftingBookCategory,
    pattern: ShapedRecipePattern,
    recipeOutput: ItemStack,
    acceptMirrored: Boolean,
) : MechanicalCraftingRecipe(
        ResourceLocation.fromNamespaceAndPath(CJConstants.MOD_ID, "copy_components_mechanical_crafting"),
        group,
        pattern.width(),
        pattern.height(),
        pattern.ingredients(),
        pattern.data,
        recipeOutput,
        acceptMirrored,
    ) {
    override fun getSerializer(): RecipeSerializer<*> = CJRecipeTypes.COPY_NBT_MECHANICAL_CRAFTING_SERIALIZER.get()

    private fun findUpgradable(container: CraftingInput): ItemStack? {
        val width = min(container.width(), getWidth())
        for (x in 0 until width) {
            for (y in 0 until min(container.height(), getHeight())) {
                val stack = container.getItem(x + y * width)
                if (stack.item is BacktankItem) return stack
            }
        }

        return null
    }

    override fun assemble(
        container: CraftingInput,
        registries: HolderLookup.Provider,
    ): ItemStack {
        val upgradeTarget = findUpgradable(container)
        val upgraded = super.assemble(container, registries)
        upgradeTarget?.let { upgraded.applyComponents(it.components) }
        return upgraded
    }

    object Serializer : MechanicalCraftingRecipe.Serializer() {
        private val CODEC: MapCodec<ShapedRecipe> =
            MechanicalCraftingRecipe.Serializer.CODEC.xmap(Serializer::from, Serializer::to)
        private val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, ShapedRecipe> =
            MechanicalCraftingRecipe.Serializer.STREAM_CODEC.map(Serializer::from, Serializer::to)

        private fun from(recipe: ShapedRecipe): ShapedRecipe =
            CopyComponentsMechanicalCraftingRecipe(
                recipe.group,
                recipe.category(),
                recipe.pattern,
                recipe.getResultItem(null),
                (recipe as? MechanicalCraftingRecipe)?.acceptsMirrored() ?: false,
            )

        private fun to(recipe: ShapedRecipe): ShapedRecipe =
            MechanicalCraftingRecipe(
                ResourceLocation.fromNamespaceAndPath(CJConstants.MOD_ID, "copy_components_mechanical_crafting"),
                recipe.group,
                recipe.getWidth(),
                recipe.getHeight(),
                recipe.getIngredients(),
                recipe.pattern.data,
                recipe.getResultItem(null),
                (recipe as? MechanicalCraftingRecipe)?.acceptsMirrored() ?: false,
            )

        override fun codec() = CODEC

        override fun streamCodec() = STREAM_CODEC
    }
}
