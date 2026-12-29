package dev.ivalea.spellengine_ethermist_compat.item;

import dev.ivalea.ethermist.item.wands.WandAttributeState;
import dev.ivalea.ethermist.item.wands.wand_handle_effects.WandHandle;
import dev.ivalea.spellengine_ethermist_compat.SpellEngineEthermistCompat;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;

public class ItemUtil {

    public static WandHandle handle(String path, Holder<Attribute> attribute, float amount, float[] color, Ingredient repair) {
        return new WandHandle(
                ResourceLocation.fromNamespaceAndPath(SpellEngineEthermistCompat.MODID, path),
                List.of(
                        new WandAttributeState.WandAttributeHolder(
                                "modify_" + path,
                                attribute,
                                ResourceLocation.fromNamespaceAndPath(SpellEngineEthermistCompat.MODID, path),
                                amount,
                                WandAttributeState.Operation.ADDITION
                        )
                ),
                color,
                () -> repair,
                true,
                false
        );
    }

}
