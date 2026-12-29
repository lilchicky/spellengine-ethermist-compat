package dev.ivalea.spellengine_ethermist_compat.item;

import dev.ivalea.ethermist.item.wands.WandAttributeState;
import dev.ivalea.ethermist.item.wands.wand_handle_effects.WandHandle;
import dev.ivalea.ethermist.util.EMRegistries;
import dev.ivalea.spellengine_ethermist_compat.SpellEngineEthermistCompat;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.spell_power.api.SpellSchools;

import java.util.List;

public class Handles {
    public static final DeferredRegister<WandHandle> WAND_HANDLES =
            DeferredRegister.create(EMRegistries.WAND_HANDLES.getRegistryName(), SpellEngineEthermistCompat.MODID);

    public static final DeferredHolder<WandHandle, WandHandle> FIRE =
            WAND_HANDLES.register("fire", () ->
                    new WandHandle(
                            ResourceLocation.fromNamespaceAndPath(SpellEngineEthermistCompat.MODID, "fire"),
                            List.of(
                                    new WandAttributeState.WandAttributeHolder(
                                            "modify_fire_power",
                                            SpellSchools.FIRE.attributeEntry,
                                            ResourceLocation.fromNamespaceAndPath(SpellEngineEthermistCompat.MODID, "fire_power"),
                                            7f,
                                            WandAttributeState.Operation.ADDITION
                                    )
                            ),
                            new float[]{0.7961f, 0.3333f, 0.0f},
                            () -> Ingredient.of(Items.BLAZE_POWDER),
                            true,
                            false
                    )
            );

    public static void register(IEventBus bus) {
        WAND_HANDLES.register(bus);
    }
}
