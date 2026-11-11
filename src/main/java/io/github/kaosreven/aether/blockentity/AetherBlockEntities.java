package io.github.kaosreven.aether.blockentity;

import io.github.kaosreven.aether.blockentity.block.BlockEntityEnchanter;
import io.github.kaosreven.aether.blockentity.block.BlockEntityFreezer;
import io.github.kaosreven.aether.blockentity.block.BlockEntityIncubator;
import io.github.kaosreven.aether.blockentity.block.BlockEntityTreasureChest;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.event.block.entity.BlockEntityRegisterEvent;

import static io.github.kaosreven.aether.Aether.NAMESPACE;

public class AetherBlockEntities {

    @EventListener
    public void registerTileEntities(BlockEntityRegisterEvent event) {
        event.register(NAMESPACE.id("treasure_chest"), BlockEntityTreasureChest.class);
        event.register(NAMESPACE.id("freezer"), BlockEntityFreezer.class);
        event.register(NAMESPACE.id("enchanter"), BlockEntityEnchanter.class);
        event.register(NAMESPACE.id("incubator"), BlockEntityIncubator.class);
    }
}
