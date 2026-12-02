package com.ryderbelserion.fusion.velocity;

import com.google.inject.Inject;
import com.ryderbelserion.fusion.runtime.FusionLibrary;
import com.ryderbelserion.fusion.runtime.objects.FusionResolver;
import com.ryderbelserion.fusion.runtime.objects.other.RemoteRepository;
import com.ryderbelserion.fusion.velocity.loader.LibraryLoader;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import org.slf4j.Logger;

import java.nio.file.Path;

@Plugin(id = "fusion", description = "The example plugin", authors = "ryderbelserion")
public class Fusion {

    private final ProxyServer server;
    private final Logger logger;
    private final Path path;

    @Inject
    public Fusion(final ProxyServer server, final Logger logger, @DataDirectory final Path path) {
        this.server = server;
        this.logger = logger;
        this.path = path;
    }

    @Subscribe
    public void onProxyInitializeEvent(ProxyInitializeEvent event) {
        this.logger.warn("The plugin is ready to go!");

        final LibraryLoader loader = new LibraryLoader(this.path, this.logger);

        loader.init();
    }
}