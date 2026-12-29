package dev.ivalea.spellengine_ethermist_compat.item;

import dev.ivalea.ethermist.item.HandleItem;
import dev.ivalea.spellengine_ethermist_compat.SpellEngineEthermistCompat;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SpellEngineEthermistCompat.MODID);

    public static final DeferredItem<Item> AIR_POWER_HANDLE = ITEMS.register("air_power_handle", () -> new HandleItem(MoreRPGHandles.AIR));
    public static final DeferredItem<Item> EARTH_POWER_HANDLE = ITEMS.register("earth_power_handle", () -> new HandleItem(MoreRPGHandles.EARTH));
    public static final DeferredItem<Item> WATER_POWER_HANDLE = ITEMS.register("water_power_handle", () -> new HandleItem(MoreRPGHandles.WATER));
    public static final DeferredItem<Item> NATURE_POWER_HANDLE = ITEMS.register("nature_power_handle", () -> new HandleItem(MoreRPGHandles.NATURE));
    public static final DeferredItem<Item> ARCANE_POWER_HANDLE = ITEMS.register("arcane_power_handle", () -> new HandleItem(Handles.ARCANE));
    public static final DeferredItem<Item> FIRE_POWER_HANDLE = ITEMS.register("fire_power_handle", () -> new HandleItem(Handles.FIRE));
    public static final DeferredItem<Item> FROST_POWER_HANDLE = ITEMS.register("frost_power_handle", () -> new HandleItem(Handles.FROST));
    public static final DeferredItem<Item> HEALING_POWER_HANDLE = ITEMS.register("healing_power_handle", () -> new HandleItem(Handles.HEALING));
    public static final DeferredItem<Item> LIGHTNING_POWER_HANDLE = ITEMS.register("lightning_power_handle", () -> new HandleItem(Handles.LIGHTNING));
    public static final DeferredItem<Item> SOUL_POWER_HANDLE = ITEMS.register("soul_power_handle", () -> new HandleItem(Handles.SOUL));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
