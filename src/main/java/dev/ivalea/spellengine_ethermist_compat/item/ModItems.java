package dev.ivalea.spellengine_ethermist_compat.item;

import dev.ivalea.ethermist.item.HandleItem;
import dev.ivalea.spellengine_ethermist_compat.SpellEngineEthermistCompat;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SpellEngineEthermistCompat.MODID);

    public static final DeferredItem<Item> FIRE_POWER_HANDLE = ITEMS.register("fire_power_handle", () -> new HandleItem(Handles.FIRE));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
