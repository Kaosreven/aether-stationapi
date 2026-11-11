package io.github.kaosreven.aether.gen.dim;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.world.dimension.Dimension;
import net.modificationstation.stationapi.api.event.registry.DimensionRegistryEvent;
import net.modificationstation.stationapi.api.registry.DimensionContainer;
import net.modificationstation.stationapi.api.util.Identifier;

import static io.github.kaosreven.aether.Aether.NAMESPACE;

public class AetherDimensions {
    public static Identifier THE_AETHER;

    @EventListener
    public void registerDimensions(DimensionRegistryEvent event) {
        event.registry.register(THE_AETHER = NAMESPACE.id("the_aether"), new DimensionContainer<Dimension>(AetherDimension::new));
    }
}
