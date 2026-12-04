package com.ryderbelserion.fusion.velocity.loader;

import com.ryderbelserion.fusion.runtime.FusionLibrary;
import com.ryderbelserion.fusion.velocity.Fusion;
import java.nio.file.Path;

public class LibraryLoader {

    private final FusionLibrary loader;
    private final Path path;

    public LibraryLoader(final Path path) {
        this.loader = new FusionLibrary(Fusion.class.getClassLoader(), this.path = path, "fusion");
    }

    public void init() {
        this.loader.load();
    }
}