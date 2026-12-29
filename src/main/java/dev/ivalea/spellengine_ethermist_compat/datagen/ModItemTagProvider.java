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
        addHandle(ModItems.FIRE_POWER_HANDLE.get());
    }

    private void addHandle(Item handle) {
        tag(EMTags.Items.DYEABLE_WANDS).add(handle);
        tag(EMTags.Items.WAND_BASE).add(handle);
        tag(EMTags.Items.HANDLES).add(handle);
    }
}
