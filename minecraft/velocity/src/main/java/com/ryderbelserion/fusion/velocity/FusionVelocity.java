package com.ryderbelserion.fusion.velocity;

import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import com.ryderbelserion.fusion.loader.FusionLoader;
import com.ryderbelserion.fusion.loader.enums.PlatformType;
import com.ryderbelserion.fusion.loader.interfaces.AbstractFusionLoader;
import com.velocitypowered.api.plugin.PluginManager;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.NullMarked;
import java.nio.file.Path;

@NullMarked
public final class FusionVelocity extends FusionKyori<Audience> implements AbstractFusionLoader {

    private final PluginManager pluginManager;
    private final ComponentLogger logger;
    private final FusionLoader loader;
    private final String namespace;
    private final Object plugin;

    public FusionVelocity(final PluginManager pluginManager, final Object plugin, final String namespace, final ComponentLogger logger, final Path path) {
        super(path);

        this.plugin = plugin;
        this.logger = logger;
        this.namespace = namespace;
        this.pluginManager = pluginManager;
        this.loader = new FusionLoader(this);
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

    @Override
    public boolean isModReady(final FusionKey key) {
        return false;
    }

    @Override
    public boolean isModReady(final String key) {
        return false;
    }

    @Override
    public String getNamespace() {
        return this.namespace.toLowerCase();
    }

    @Override
    public String papi(final Audience sender, final String message) {
        return message;
    }

    @Override
    public void addClassPath(final Path path) {
        this.pluginManager.addToClasspath(this.plugin, path);
    }

    @Override
    public Path getCache() {
        return this.path.resolve(".libs");
    }

    @Override
    public String getUserAgent() {
        return this.namespace;
    }

    @Override
    public PlatformType getType() {
        return PlatformType.velocity;
    }

    public FusionLoader getLoader() {
        return this.loader;
    }
}