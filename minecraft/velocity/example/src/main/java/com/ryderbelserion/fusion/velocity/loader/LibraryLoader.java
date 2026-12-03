package com.ryderbelserion.fusion.velocity.loader;

import com.ryderbelserion.fusion.runtime.FusionLibrary;
import com.ryderbelserion.fusion.runtime.objects.other.RemoteRepository;
import com.ryderbelserion.fusion.velocity.enums.LibraryEnum;
import org.slf4j.Logger;
import java.nio.file.Path;

public class LibraryLoader {

    private final FusionLibrary library;
    private final Logger logger;

    public LibraryLoader(final Path path, final Logger logger) {
        this.library = new FusionLibrary(path, "fusion");
        this.logger = logger;
    }

    public void init() {
        this.library.init();

        this.library.addRepository(RemoteRepository.builder("default", "https://repo.crazycrew.us/releases/", "crazycrew-releases").build());
        this.library.addRepository(RemoteRepository.builder("lucko", "https://libraries.luckperms.net/", "luckperms").build());

        for (final LibraryEnum index : LibraryEnum.values()) {
            this.library.addDependency(index.getDependency());
        }

        this.library.load();
    }

    public FusionLibrary getFusionLibrary() {
        return this.library;
    }
}