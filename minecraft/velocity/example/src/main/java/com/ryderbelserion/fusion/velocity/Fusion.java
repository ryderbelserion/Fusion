package com.ryderbelserion.fusion.velocity;

import com.google.inject.Inject;
import com.ryderbelserion.fusion.velocity.loader.LibraryManager;
import com.ryderbelserion.laser.core.objects.keys.LaserKey;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import java.nio.file.Path;

@Plugin(id = "fusion", description = "The example plugin", authors = "ryderbelserion", version = "1.0.0")
public class Fusion {

    private static Fusion fusion;

    private final ProxyServer server;
    private final Logger logger;
    private final Path path;

    @Inject
    public Fusion(final ProxyServer server, final Logger logger, @DataDirectory final Path path) {
        this.logger = logger;
        this.server = server;
        this.path = path;
    }

    private LibraryManager manager;
    private FusionVelocity velocity;

    @Subscribe
    public void onProxyInitializeEvent(ProxyInitializeEvent event) {
        fusion = this;

        this.velocity = new FusionVelocity(
                this.server.getPluginManager(),
                this,
                "fusion",
                ComponentLogger.logger("fusion"),
                this.path
        );

        this.manager = new LibraryManager(this.velocity);

        this.manager.init(); // download dependencies, soon to be where the logic for adding to classpaths as soon as I finish it.

        this.logger.warn("Key: {}", LaserKey.of("test").name());
    }

    public @NonNull final LibraryManager getManager() {
        return this.manager;
    }

    public @NonNull static Fusion getFusion() {
        return fusion;
    }
}