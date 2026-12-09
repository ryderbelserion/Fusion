package com.ryderbelserion.fusion.core.registry.mods.objects;

import com.ryderbelserion.fusion.api.FusionProvider;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.core.FusionCore;
import com.ryderbelserion.fusion.api.interfaces.mods.types.AbstractMod;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class Mod extends AbstractMod {

    private final FusionCore fusion = FusionProvider.api();

    public Mod(final FusionKey key) {
        super(key);
    }

    @Override
    public boolean isEnabled() {
        return this.fusion.isModReady(getKey());
    }
}