package com.ryderbelserion.fusion.fabric;

import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import com.ryderbelserion.fusion.kyori.permissions.PermissionContext;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import java.nio.file.Path;

@NullMarked
public class FusionFabric extends FusionKyori<Audience> {

    private final String namespace;

    public FusionFabric(final Path path, final String namespace) {
        super(path, ComponentLogger.logger(this.namespace = namespace));
    }

    @Override
    public FusionFabric init() {
        super.init();

        return this;
    }

    @Override
    public String papi(@Nullable final Audience sender, final String message) {
        return message;
    }

    @Override
    public void registerPermission(final PermissionContext context) {
        
    }

    @Override
    public final boolean isModReady(final FusionKey key) {
        return isModReady(key.getValue());
    }

    @Override
    public final boolean isModReady(final String key) {
        return true;
    }

    @Override
    public final String getNamespace() {
        return this.namespace;
    }
}