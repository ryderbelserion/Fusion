package com.ryderbelserion.fusion.fabric;

import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.core.FusionCore;
import net.fabricmc.loader.api.FabricLoader;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.NullMarked;
import java.nio.file.Path;

@NullMarked
public final class FusionFabric extends FusionCore<Audience> {

    private final FabricLoader loader = FabricLoader.getInstance();
    private final ComponentLogger logger;

    public FusionFabric(final Path path, final String namespace) {
        super(path, namespace);

        this.logger = ComponentLogger.logger(namespace);
    }

    @Override
    public FusionFabric init() {
        super.init();

        return this;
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
        return isModReady(key.getValue());
    }

    @Override
    public boolean isModReady(final String key) {
        return this.loader.isModLoaded(key);
    }
}