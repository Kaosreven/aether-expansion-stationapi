package io.github.kaosreven.aetherex.events.common;

import io.github.kaosreven.aetherex.optional.AetherExConfig;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.event.mod.InitEvent;
import net.modificationstation.stationapi.api.resource.ResourceManagerHelper;
import net.modificationstation.stationapi.api.resource.ResourcePackActivationType;

import static io.github.kaosreven.aetherex.AetherEx.NAMESPACE;

public class AetherExResourcePack {

    @EventListener
    public void registerResourcePacks(InitEvent event) {
        if (AetherExConfig.CONFIG.EnableFancyGui) {
            ModContainer container = FabricLoader.getInstance().getModContainer(NAMESPACE.toString()).orElseThrow();
            ResourceManagerHelper.registerBuiltinResourcePack(NAMESPACE.id("aether_expansion_gui"), container, "AetherEXGUI", ResourcePackActivationType.ALWAYS_ENABLED);
        }
    }
}
