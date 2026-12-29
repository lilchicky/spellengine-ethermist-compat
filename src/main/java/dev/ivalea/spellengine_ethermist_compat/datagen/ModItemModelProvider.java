package dev.ivalea.spellengine_ethermist_compat.datagen;

import dev.ivalea.ethermist.Ethermist;
import dev.ivalea.spellengine_ethermist_compat.SpellEngineEthermistCompat;
import dev.ivalea.spellengine_ethermist_compat.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, SpellEngineEthermistCompat.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        wandHandle(ModItems.ARCANE_POWER_HANDLE);
        wandHandle(ModItems.FIRE_POWER_HANDLE);
        wandHandle(ModItems.FROST_POWER_HANDLE);
        wandHandle(ModItems.HEALING_POWER_HANDLE);
        wandHandle(ModItems.LIGHTNING_POWER_HANDLE);
        wandHandle(ModItems.SOUL_POWER_HANDLE);

        wandHandle(ModItems.AIR_POWER_HANDLE);
        wandHandle(ModItems.EARTH_POWER_HANDLE);
        wandHandle(ModItems.WATER_POWER_HANDLE);
        wandHandle(ModItems.NATURE_POWER_HANDLE);
    }

    public void wandHandle(DeferredItem<?> item) {
        this.withExistingParent(item.getId().getPath(),
                        ResourceLocation.parse("item/handheld"))
                .texture("layer0", ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "item/wands/handles/wand_handle_empty_base"))
                .texture("layer1", ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "item/wands/handles/wand_handle_empty_tier"))
                .texture("layer2", ResourceLocation.fromNamespaceAndPath(Ethermist.MODID, "item/wands/handles/wand_handle_empty_gems"));
    }
}
