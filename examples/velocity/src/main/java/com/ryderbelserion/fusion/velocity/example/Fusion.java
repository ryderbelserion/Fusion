package com.ryderbelserion.fusion.velocity.example;

import com.google.inject.Inject;
import com.ryderbelserion.fusion.addons.ExtensionManager;
import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.velocity.FusionVelocity;
import com.ryderbelserion.laser.core.objects.keys.LaserKey;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.PluginDescription;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import java.nio.file.Path;

@Plugin(id = "fusion", description = "The example plugin", authors = "ryderbelserion", version = "1.0.0")
public class Fusion {

    private final PluginDescription plugin;
    private final ComponentLogger logger;
    private final ProxyServer server;
    private final Path path;

    @Inject
    public Fusion(final ComponentLogger logger, final PluginDescription plugin, final ProxyServer server, @DataDirectory final Path path) {
        this.logger = logger;
        this.plugin = plugin;
        this.server = server;
        this.path = path;
    }

    @Subscribe
    public void onProxyInitializeEvent(ProxyInitializeEvent event) {
        final FusionVelocity fusion = new FusionVelocity(
                this.logger,
                this.plugin.getId(),
                this.server,
                this.path
        );

        fusion.init();

        fusion.log(true, Level.warn, "Key: %s", LaserKey.of("test").name());

        final ExtensionManager extensionManager = new ExtensionManager(this.path.resolve("extensions"));
        extensionManager.init(fusion.getDepth());
    }
}