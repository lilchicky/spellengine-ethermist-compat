package dev.ivalea.spellengine_ethermist_compat.datagen;

import dev.ivalea.spellengine_ethermist_compat.SpellEngineEthermistCompat;
import dev.ivalea.spellengine_ethermist_compat.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SpellEngineEthermistCompat.MODID);

    public static final Supplier<CreativeModeTab> ITEM_TAB = CREATIVE_TAB.register("item_tab", () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.FIRE_POWER_HANDLE.get()))
            .title(Component.translatable("creativetab.spellengine_ethermist_compat.item_tab"))
            .displayItems(((itemDisplayParameters, output) -> {

                output.accept(ModItems.ARCANE_POWER_HANDLE);
                output.accept(ModItems.FIRE_POWER_HANDLE);
                output.accept(ModItems.FROST_POWER_HANDLE);
                output.accept(ModItems.HEALING_POWER_HANDLE);
                output.accept(ModItems.LIGHTNING_POWER_HANDLE);
                output.accept(ModItems.SOUL_POWER_HANDLE);

                output.accept(ModItems.AIR_POWER_HANDLE);
                output.accept(ModItems.EARTH_POWER_HANDLE);
                output.accept(ModItems.WATER_POWER_HANDLE);
                output.accept(ModItems.NATURE_POWER_HANDLE);

            }))
            .build()
    );

    public static void register(IEventBus bus) {
        CREATIVE_TAB.register(bus);
    }

}
