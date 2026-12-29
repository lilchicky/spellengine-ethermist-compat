package dev.ivalea.spellengine_ethermist_compat;

import dev.ivalea.ethermist.datagen.tags.EMTags;
import dev.ivalea.ethermist.item.wands.WandItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.spell_engine.api.spell.SpellDataComponents;
import net.spell_engine.api.spell.container.SpellContainers;

@EventBusSubscriber(modid = SpellEngineEthermistCompat.MODID)
public class SpellEngineEthermistCompatCommon {
    @SubscribeEvent
    public static void addComponents(ModifyDefaultComponentsEvent event) {
        event.modifyMatching(
                item -> item instanceof WandItem,
                builder -> builder.set(
                        SpellDataComponents.SPELL_CONTAINER,
                        SpellContainers.forMagicWeapon()
                )
        );
    }
}
