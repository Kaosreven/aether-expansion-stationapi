package io.github.kaosreven.aetherex.events.common;

import io.github.kaosreven.aetherex.entity.EntityOrangeMoa;
import io.github.kaosreven.aetherex.entity.projectile.*;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.event.entity.EntityRegisterEvent;
import net.modificationstation.stationapi.api.event.registry.EntityHandlerRegistryEvent;
import net.modificationstation.stationapi.api.event.registry.MobHandlerRegistryEvent;
import net.modificationstation.stationapi.api.registry.Registry;

import static io.github.kaosreven.aetherex.AetherEx.NAMESPACE;

public class AetherExEntities {

    @EventListener
    public void registerEntities(EntityRegisterEvent event) {
        event.register(NAMESPACE.id("FiroBallEx"), EntityFiroBallEx.class);
        event.register(NAMESPACE.id("UnholyArrow"), EntityUnholyArrow.class);
        event.register(NAMESPACE.id("UnholySwordDart"), EntityUnholySwordDart.class);
        event.register(NAMESPACE.id("OrangeMoa"), EntityOrangeMoa.class);
    }

    @EventListener
    public void registerMobHandlers(MobHandlerRegistryEvent event) {
        Registry.register(event.registry, NAMESPACE.id("OrangeMoa"), EntityOrangeMoa::new);
    }

    @EventListener
    public void registerEntityHandlers(EntityHandlerRegistryEvent event) {
        Registry.register(event.registry, NAMESPACE.id("FiroBallEx"), EntityFiroBallEx::new);
        Registry.register(event.registry, NAMESPACE.id("UnholyArrow"), EntityUnholyArrow::new);
        Registry.register(event.registry, NAMESPACE.id("UnholySwordDart"), EntityUnholySwordDart::new);
    }
}
