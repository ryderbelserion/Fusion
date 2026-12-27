package com.ryderbelserion.fusion.velocity;

import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.core.FusionCore;
import com.ryderbelserion.fusion.core.permissions.PermissionContext;
import com.ryderbelserion.fusion.impl.keys.RootKeys;
import com.velocitypowered.api.plugin.PluginManager;
import com.velocitypowered.api.proxy.ProxyServer;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.NullMarked;
import java.nio.file.Path;

@NullMarked
public final class FusionVelocity extends FusionCore<Audience> {

    private final PluginManager pluginManager;
    private final ComponentLogger logger;
    private final ProxyServer server;

    public FusionVelocity(final ComponentLogger logger, final String namespace, final ProxyServer server, final Path path) {
        super(path, namespace, RootKeys.class);

        this.logger = logger;
        this.server = server;

        this.pluginManager = this.server.getPluginManager();
    }

    @Override
    public void registerPermission(final PermissionContext context) {
        // doesn't do anything on velocity.
    }

    @Override
    public boolean isModReady(final FusionKey key) {
        return isModReady(key.getValue());
    }

    @Override
    public boolean isModReady(final String key) { // lowercase because velocity id's don't accept capitalization.
        return this.pluginManager.isLoaded(key.toLowerCase());
    }

    @Override
    public void log(final boolean isVerbose, final Level level, final String message, final Exception exception, final Object... args) {
        if (!isVerbose) return;

        final Component component = asComponent(message.formatted(args));

        switch (level) {
            case warn -> this.logger.warn(component, exception);
            case error -> this.logger.error(component, exception);
            case info -> this.logger.info(component, exception);
        }
    }

    @Override
    public void log(final boolean isVerbose, final Level level, final String message, final Object... args) {
        if (!isVerbose) return;

        final Component component = asComponent(message.formatted(args));

        switch (level) {
            case warn -> this.logger.warn(component);
            case error -> this.logger.error(component);
            case info -> this.logger.info(component);
        }
    }
}