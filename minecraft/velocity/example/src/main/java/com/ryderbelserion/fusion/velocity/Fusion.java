package com.ryderbelserion.fusion.velocity;

import com.google.inject.Inject;
import com.ryderbelserion.fusion.velocity.loader.LibraryLoader;
import com.ryderbelserion.laser.core.objects.keys.LaserKey;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import java.nio.file.Path;

@Plugin(id = "fusion", description = "The example plugin", authors = "ryderbelserion", version = "1.0.0")
public class Fusion {

    private static Fusion fusion;

    private final ProxyServer server;
    private final Logger logger;
    private final Path path;

    private final LibraryLoader loader;

    @Inject
    public Fusion(final ProxyServer server, final Logger logger, @DataDirectory final Path path) {
        this.loader = new LibraryLoader(this.path = path, this.logger = logger);
        this.server = server;
    }

    @Subscribe
    public void onProxyInitializeEvent(ProxyInitializeEvent event) {
        fusion = this;

        this.logger.warn("The plugin is ready to go!");

        this.loader.init();

        final LaserKey key = LaserKey.of("example");

        this.logger.warn("Key: {}", key.hashCode());
    }

    public @NonNull final LibraryLoader getLoader() {
        return this.loader;
    }

    public @NonNull static Fusion getFusion() {
        return fusion;
    }
}