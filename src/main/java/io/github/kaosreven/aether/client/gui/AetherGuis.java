package io.github.kaosreven.aether.client.gui;

import io.github.kaosreven.aether.blockentity.block.*;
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

import static io.github.kaosreven.aether.Aether.NAMESPACE;

public class AetherGuis {

    @Environment(EnvType.CLIENT)
    @EventListener
    public void registerGuiHandlers(GuiHandlerRegistryEvent event) {
        GuiHandlerRegistry registry = event.registry;
        Registry.register(registry, NAMESPACE.id("treasure_chest"), new GuiHandler((GuiHandler.ScreenFactoryNoMessage) this::openTreasureChest, BlockEntityTreasureChest::new));
        Registry.register(registry, NAMESPACE.id("freezer"), new GuiHandler((GuiHandler.ScreenFactoryNoMessage) this::openFreezer, BlockEntityFreezer::new));
        Registry.register(registry, NAMESPACE.id("enchanter"), new GuiHandler((GuiHandler.ScreenFactoryNoMessage) this::openEnchanter, BlockEntityEnchanter::new));
        Registry.register(registry, NAMESPACE.id("incubator"), new GuiHandler((GuiHandler.ScreenFactoryNoMessage) this::openIncubator, BlockEntityIncubator::new));
    }

    @Environment(EnvType.CLIENT)
    public HandledScreen openTreasureChest(PlayerEntity player, Inventory inventoryBase) {
        return new GuiTreasureChest(player.inventory, (BlockEntityTreasureChest) inventoryBase);
    }

    @Environment(EnvType.CLIENT)
    public HandledScreen openFreezer(PlayerEntity player, Inventory inventoryBase) {
        return new GuiFreezer(player.inventory, (BlockEntityFreezer) inventoryBase);
    }

    @Environment(EnvType.CLIENT)
    public HandledScreen openEnchanter(PlayerEntity player, Inventory inventoryBase) {
        return new GuiEnchanter(player.inventory, (BlockEntityEnchanter) inventoryBase);
    }

    @Environment(EnvType.CLIENT)
    public HandledScreen openIncubator(PlayerEntity player, Inventory inventoryBase) {
        return new GuiIncubator(player.inventory, (BlockEntityIncubator) inventoryBase);
    }
}
