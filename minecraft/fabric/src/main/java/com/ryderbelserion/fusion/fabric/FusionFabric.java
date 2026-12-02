package com.ryderbelserion.fusion.fabric;

import com.ryderbelserion.fusion.core.FusionCore;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import net.minecraft.commands.CommandSourceStack;
import org.jspecify.annotations.NonNull;
import java.nio.file.Path;

public abstract class FusionFabric extends FusionKyori<CommandSourceStack> {

    public FusionFabric(@NonNull final Path path) {
        super(path);
    }

    @Override
    public @NonNull FusionFabric post() {
        return this;
    }

    @Override
    public @NonNull FusionCore reload() {
        super.reload();

        return this;
    }
}