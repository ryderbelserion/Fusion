package com.ryderbelserion.fusion.fabric.example;

import com.ryderbelserion.fusion.fabric.FusionFabric;
import net.fabricmc.api.DedicatedServerModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Path;

public class Fusion implements DedicatedServerModInitializer {

    private final Path directory = FabricLoader.getInstance().getConfigDir().resolve("fusion");

    @Override
    public void onInitializeServer() {
        final FusionFabric fusion = new FusionFabric(
                this.directory,
                "fusion"
        );

        fusion.init();
    }
}