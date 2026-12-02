package com.ryderbelserion.fusion.velocity.loader;

import com.ryderbelserion.fusion.runtime.FusionLibrary;
import com.ryderbelserion.fusion.runtime.objects.FusionResolver;
import com.ryderbelserion.fusion.runtime.objects.other.RemoteRepository;
import com.ryderbelserion.fusion.velocity.enums.LibraryEnum;
import org.slf4j.Logger;
import java.nio.file.Path;

public class LibraryLoader {

    private final FusionLibrary fusionLibrary;
    private final Logger logger;

    public LibraryLoader(final Path path, final Logger logger) {
        this.fusionLibrary = new FusionLibrary(path, "fusion-velocity-example");
        this.logger = logger;
    }

    public void init() {
        this.fusionLibrary.init();

        final FusionResolver resolver = this.fusionLibrary.getResolver();

        resolver.addRepository(RemoteRepository.builder("default", "https://repo.crazycrew.us/releases/", "crazycrew-releases").build());

        for (final LibraryEnum index : LibraryEnum.values()) {
            resolver.addDependency(index.getDependency());
        }

        this.fusionLibrary.resolve();
    }
}