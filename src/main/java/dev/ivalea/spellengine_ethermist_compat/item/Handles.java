package dev.ivalea.spellengine_ethermist_compat.item;

import dev.ivalea.ethermist.item.wands.wand_handle_effects.WandHandle;
import dev.ivalea.ethermist.util.EMRegistries;
import dev.ivalea.spellengine_ethermist_compat.SpellEngineEthermistCompat;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.spell_power.api.SpellSchools;

public class Handles {
    public static final DeferredRegister<WandHandle> WAND_HANDLES =
            DeferredRegister.create(EMRegistries.WAND_HANDLES.getRegistryName(), SpellEngineEthermistCompat.MODID);

    public static final DeferredHolder<WandHandle, WandHandle> ARCANE = WAND_HANDLES.register("arcane", () -> ItemUtil.handle(
            "arcane",
            SpellSchools.ARCANE.attributeEntry,
            7f,
            new float[]{0.8784f, 0.2471f, 0.8471f},
            Ingredient.of(Items.AMETHYST_SHARD)
    ));

    public static final DeferredHolder<WandHandle, WandHandle> FIRE = WAND_HANDLES.register("fire", () -> ItemUtil.handle(
            "fire",
            SpellSchools.FIRE.attributeEntry,
            7f,
            new float[]{0.7961f, 0.3333f, 0.0f},
            Ingredient.of(Items.BLAZE_POWDER)
    ));

    public static final DeferredHolder<WandHandle, WandHandle> FROST = WAND_HANDLES.register("frost", () -> ItemUtil.handle(
            "frost",
            SpellSchools.FROST.attributeEntry,
            7f,
            new float[]{0.6863f, 0.8588f, 0.9608f},
            Ingredient.of(Items.PACKED_ICE)
    ));

    public static final DeferredHolder<WandHandle, WandHandle> HEALING = WAND_HANDLES.register("healing", () -> ItemUtil.handle(
            "healing",
            SpellSchools.HEALING.attributeEntry,
            7f,
            new float[]{0.5765f, 0.9137f, 0.7451f},
            Ingredient.of(Items.GHAST_TEAR)
    ));

    public static final DeferredHolder<WandHandle, WandHandle> LIGHTNING = WAND_HANDLES.register("lightning", () -> ItemUtil.handle(
            "lightning",
            SpellSchools.LIGHTNING.attributeEntry,
            7f,
            new float[]{0.4902f, 0.9765f, 1.0f},
            Ingredient.of(Items.LIGHTNING_ROD)
    ));

    public static final DeferredHolder<WandHandle, WandHandle> SOUL = WAND_HANDLES.register("soul", () -> ItemUtil.handle(
            "soul",
            SpellSchools.SOUL.attributeEntry,
            7f,
            new float[]{0.6627f, 0.6627f, 0.6627f},
            Ingredient.of(Items.WITHER_ROSE)
    ));

    public static void register(IEventBus bus) {
        WAND_HANDLES.register(bus);
    }
}
