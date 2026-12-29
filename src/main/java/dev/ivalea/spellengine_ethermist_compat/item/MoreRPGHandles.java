package dev.ivalea.spellengine_ethermist_compat.item;

import com.mrpg_lib.compat.spell_power.MoreSpellSchools;
import dev.ivalea.ethermist.item.wands.wand_handle_effects.WandHandle;
import dev.ivalea.ethermist.util.EMRegistries;
import dev.ivalea.spellengine_ethermist_compat.SpellEngineEthermistCompat;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MoreRPGHandles {

    public static final DeferredRegister<WandHandle> WAND_HANDLES =
            DeferredRegister.create(EMRegistries.WAND_HANDLES.getRegistryName(), SpellEngineEthermistCompat.MODID);

    public static final DeferredHolder<WandHandle, WandHandle> AIR = WAND_HANDLES.register("air", () -> ItemUtil.handle(
            "air",
            MoreSpellSchools.AIR.attributeEntry,
            7f,
            new float[]{0.6627f, 0.6627f, 0.6627f},
            Ingredient.of(Items.WIND_CHARGE)
    ));

    public static final DeferredHolder<WandHandle, WandHandle> EARTH = WAND_HANDLES.register("earth", () -> ItemUtil.handle(
            "earth",
            MoreSpellSchools.EARTH.attributeEntry,
            7f,
            new float[]{0.3098f, 0.0824f, 0.0275f},
            Ingredient.of(Items.DIRT)
    ));

    public static final DeferredHolder<WandHandle, WandHandle> WATER = WAND_HANDLES.register("water", () -> ItemUtil.handle(
            "water",
            MoreSpellSchools.WATER.attributeEntry,
            7f,
            new float[]{0.2196f, 0.1333f, 0.8039f},
            Ingredient.of(Items.KELP)
    ));

    public static final DeferredHolder<WandHandle, WandHandle> NATURE = WAND_HANDLES.register("nature", () -> ItemUtil.handle(
            "nature",
            MoreSpellSchools.NATURE.attributeEntry,
            7f,
            new float[]{0.4941f, 0.5490f, 0.3294f},
            Ingredient.of(ItemTags.SAPLINGS)
    ));

    public static void register(IEventBus bus) {
        WAND_HANDLES.register(bus);
    }

}
