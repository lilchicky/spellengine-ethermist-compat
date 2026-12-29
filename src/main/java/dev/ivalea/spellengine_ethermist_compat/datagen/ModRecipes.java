package dev.ivalea.spellengine_ethermist_compat.datagen;

import dev.ivalea.ethermist.item.EMItems;
import dev.ivalea.spellengine_ethermist_compat.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipes extends RecipeProvider implements IConditionBuilder {

    public ModRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {

        addHandleRecipe(ModItems.ARCANE_POWER_HANDLE.get(), Items.AMETHYST_SHARD, output);
        addHandleRecipe(ModItems.FIRE_POWER_HANDLE.get(), Items.BLAZE_POWDER, output);
        addHandleRecipe(ModItems.FROST_POWER_HANDLE.get(), Items.PACKED_ICE, output);
        addHandleRecipe(ModItems.HEALING_POWER_HANDLE.get(), Items.GHAST_TEAR, output);
        addHandleRecipe(ModItems.LIGHTNING_POWER_HANDLE.get(), Items.LIGHTNING_ROD, output);
        addHandleRecipe(ModItems.SOUL_POWER_HANDLE.get(), Items.WITHER_ROSE, output);

        addHandleRecipe(ModItems.AIR_POWER_HANDLE.get(), Items.WITHER_ROSE, output);
        addHandleRecipe(ModItems.EARTH_POWER_HANDLE.get(), Items.DIRT, output);
        addHandleRecipe(ModItems.WATER_POWER_HANDLE.get(), Items.KELP, output);
        addHandleRecipe(ModItems.NATURE_POWER_HANDLE.get(), ItemTags.SAPLINGS, output);

    }

    protected static void addHandleRecipe(Item handle, TagKey<Item> gem, RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, handle, 1)
                .pattern(" ba")
                .pattern("bcb")
                .pattern("ab ")
                .define('a', Items.AMETHYST_SHARD)
                .define('b', Items.STICK)
                .define('c', gem)
                .unlockedBy("has_amethyst_shard", has(Items.AMETHYST_SHARD))
                .unlockedBy("has_" + gem.location().getPath(), has(gem)).save(output);
    }

    protected static void addHandleRecipe(Item handle, Item gem, RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, handle, 1)
                .pattern(" ba")
                .pattern("bcb")
                .pattern("ab ")
                .define('a', Items.AMETHYST_SHARD)
                .define('b', Items.STICK)
                .define('c', gem)
                .unlockedBy("has_amethyst_shard", has(Items.AMETHYST_SHARD))
                .unlockedBy("has_" + BuiltInRegistries.ITEM.getKey(gem), has(gem)).save(output);
    }
}
