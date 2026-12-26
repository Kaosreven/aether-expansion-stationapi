package io.github.kaosreven.aetherex.events.client;

import io.github.kaosreven.aetherex.block.blockentity.BlockEntityAdvancedIncubator;
import io.github.kaosreven.aetherex.client.gui.GuiAdvancedIncubator;
import io.github.kaosreven.aetherex.client.gui.GuiLoreBookshelf;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.modificationstation.stationapi.api.client.gui.screen.GuiHandler;
import net.modificationstation.stationapi.api.client.registry.GuiHandlerRegistry;
import net.modificationstation.stationapi.api.event.registry.GuiHandlerRegistryEvent;
import net.modificationstation.stationapi.api.registry.Registry;

import static io.github.kaosreven.aetherex.AetherEx.NAMESPACE;

public class AetherExGuis {

    @Environment(EnvType.CLIENT)
    @EventListener
    public void registerGuiHandlers(GuiHandlerRegistryEvent event) {
        GuiHandlerRegistry registry = event.registry;
        Registry.register(registry, NAMESPACE.id("advanced_incubator"), new GuiHandler((GuiHandler.ScreenFactoryNoMessage) this::openAdvancedIncubator, BlockEntityAdvancedIncubator::new));
        Registry.register(registry, NAMESPACE.id("openLoreBookshelf"), new GuiHandler((GuiHandler.ScreenFactoryNoMessage) this::openLoreBookshelf, () -> null));
    }

    @Environment(EnvType.CLIENT)
    public HandledScreen openAdvancedIncubator(PlayerEntity player, Inventory inventoryBase) {
        return new GuiAdvancedIncubator(player.inventory, (BlockEntityAdvancedIncubator) inventoryBase);
    }

    @Environment(EnvType.CLIENT)
    public HandledScreen openLoreBookshelf(PlayerEntity player, Inventory inventoryBase) {
        return new GuiLoreBookshelf(player.inventory, 0);
    }
}
