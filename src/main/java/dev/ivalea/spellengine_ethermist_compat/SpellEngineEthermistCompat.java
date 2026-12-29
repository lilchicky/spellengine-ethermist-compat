package dev.ivalea.spellengine_ethermist_compat;

import dev.ivalea.spellengine_ethermist_compat.datagen.ModCreativeTab;
import dev.ivalea.spellengine_ethermist_compat.item.Handles;
import dev.ivalea.spellengine_ethermist_compat.item.ModItems;
import dev.ivalea.spellengine_ethermist_compat.item.MoreRPGHandles;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(SpellEngineEthermistCompat.MODID)
public class SpellEngineEthermistCompat {

    public static final String MODID = "spellengine_ethermist_compat";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SpellEngineEthermistCompat(IEventBus bus, ModContainer modContainer) {
        NeoForge.EVENT_BUS.register(this);

        Handles.register(bus);
        MoreRPGHandles.register(bus);

        ModItems.register(bus);

        ModCreativeTab.register(bus);
    }

    @SubscribeEvent
    public void onServerTick(ServerTickEvent.Post event) {

    }
}
