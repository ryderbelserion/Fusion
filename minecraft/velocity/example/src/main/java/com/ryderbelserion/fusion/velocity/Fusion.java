package com.ryderbelserion.fusion.velocity;

import com.google.inject.Inject;
import com.ryderbelserion.fusion.velocity.loader.LibraryLoader;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import java.nio.file.Path;
import java.util.Base64;
import java.util.HexFormat;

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

        this.logger.warn("Value: {}", HexFormat.of().formatHex(Base64.getDecoder().decode("B8Y0QFmvMKE1FEIJx8i9ZmuIIxJEIuyFmGTSCdSrfKE=")));

        this.loader.init();
    }

    public @NonNull final LibraryLoader getLoader() {
        return this.loader;
    }

    public @NonNull static Fusion getFusion() {
        return fusion;
    }
}