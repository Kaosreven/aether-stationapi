package io.github.kaosreven.aether;

import io.github.kaosreven.aether.network.MountInputPacket;
import net.fabricmc.api.ModInitializer;
import net.modificationstation.stationapi.api.util.Identifier;
import net.modificationstation.stationapi.api.util.Namespace;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Aether implements ModInitializer {
    @SuppressWarnings("UnstableApiUsage")
    public static final Namespace NAMESPACE = Namespace.resolve();
    public static final Logger LOGGER = NAMESPACE.getLogger("AetherEx");

    @Override
    public void onInitialize() {
        //MountInputPacket.register();
        //String stapi_version = String.valueOf(FabricLoader.getInstance().getModContainer("station-api-base").get().getMetadata().getVersion());
    }
}
