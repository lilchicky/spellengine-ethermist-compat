package dev.ivalea.spellengine_ethermist_compat.datagen;

import dev.ivalea.ethermist.item.EMItems;
import dev.ivalea.spellengine_ethermist_compat.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipes extends RecipeProvider implements IConditionBuilder {

    public ModRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.FIRE_POWER_HANDLE, 1)
                .pattern(" ba")
                .pattern("bcb")
                .pattern("ab ")
                .define('a', Items.AMETHYST_SHARD)
                .define('b', Items.STICK)
                .define('c', Items.BLAZE_POWDER)
                .unlockedBy("has_amethyst_shard", has(Items.AMETHYST_SHARD))
                .unlockedBy("has_blaze_powder", has(Items.BLAZE_POWDER)).save(output);

    }
}
