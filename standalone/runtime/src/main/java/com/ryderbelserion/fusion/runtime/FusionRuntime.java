package com.ryderbelserion.fusion.runtime;

import org.jspecify.annotations.NullMarked;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@SuppressWarnings("ClassCanBeRecord")
@NullMarked
public final class FusionRuntime {

    private final Path path;

    public FusionRuntime(final Path path) {
        this.path = path.resolve(".libs");
    }

    public void init() {
        try {
            Files.createDirectories(this.path);
        } catch (final IOException exception) {
            //todo() proper logging
        }
    }

    public Path getPath() {
        return this.path;
    }
}