package dev.ivalea.spellengine_ethermist_compat.datagen;

import dev.ivalea.ethermist.Ethermist;
import dev.ivalea.ethermist.util.EMDamageTypes;
import dev.ivalea.spellengine_ethermist_compat.SpellEngineEthermistCompat;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.spell_engine.api.tags.SpellEngineDamageTypeTags;
import net.spell_power.api.SpellPowerTags;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModDamageTypeTagProvider extends DamageTypeTagsProvider {

    public ModDamageTypeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, SpellEngineEthermistCompat.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(SpellPowerTags.DamageTypes.ALL)
                .add(EMDamageTypes.GENERIC_MAGIC)
                .add(EMDamageTypes.POISON_MAGIC)
                .add(EMDamageTypes.FLAME_MAGIC)
                .add(EMDamageTypes.WITHER_MAGIC)
                .add(EMDamageTypes.LEVITATION_MAGIC)
                .add(EMDamageTypes.WITCH_MAGIC)
                .add(EMDamageTypes.HEAVY_MAGIC)
                .add(EMDamageTypes.FROZEN_MAGIC)
                .add(EMDamageTypes.GLASS_MAGIC)
                .add(EMDamageTypes.GLIMMERBUG_MAGIC)
                .add(EMDamageTypes.FORGEMASTER_MAGIC)
                .add(EMDamageTypes.FORGEMASTER_SHOT);
    }
}
