package dev.ivalea.spellengine_ethermist_compat.datagen;

import dev.ivalea.ethermist.datagen.tags.EMTags;
import dev.ivalea.spellengine_ethermist_compat.SpellEngineEthermistCompat;
import dev.ivalea.spellengine_ethermist_compat.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {

    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                              CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, SpellEngineEthermistCompat.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        addHandle(ModItems.ARCANE_POWER_HANDLE.get());
        addHandle(ModItems.FIRE_POWER_HANDLE.get());
        addHandle(ModItems.FROST_POWER_HANDLE.get());
        addHandle(ModItems.HEALING_POWER_HANDLE.get());
        addHandle(ModItems.LIGHTNING_POWER_HANDLE.get());
        addHandle(ModItems.SOUL_POWER_HANDLE.get());

        addHandle(ModItems.AIR_POWER_HANDLE.get());
        addHandle(ModItems.EARTH_POWER_HANDLE.get());
        addHandle(ModItems.WATER_POWER_HANDLE.get());
        addHandle(ModItems.NATURE_POWER_HANDLE.get());
    }

    private void addHandle(Item handle) {
        tag(EMTags.Items.DYEABLE_WANDS).add(handle);
        tag(EMTags.Items.WAND_BASE).add(handle);
        tag(EMTags.Items.HANDLES).add(handle);
    }
}
