package com.ryderbelserion.fusion.velocity.loader;

import com.ryderbelserion.fusion.loader.FusionLoader;
import com.ryderbelserion.fusion.loader.objects.RemoteRepository;
import com.ryderbelserion.fusion.velocity.FusionVelocity;
import com.ryderbelserion.fusion.velocity.enums.LibraryEnum;
import java.nio.file.Path;

public class LibraryManager {

    private final FusionLoader loader;
    private final Path path;

    public LibraryManager(final FusionVelocity fusion) {
        this.loader = fusion.getLoader();
        this.path = fusion.getCache();
    }

    public void init() {
        this.loader.init();

        this.loader.addRepository(RemoteRepository.builder("default", "https://repo.crazycrew.us/releases/", "crazycrew-releases").build());
        this.loader.addRepository(RemoteRepository.builder("lucko", "https://libraries.luckperms.net/", "luckperms").build());

        for (final LibraryEnum index : LibraryEnum.values()) {
            this.loader.addDependency(index.getDependency());
        }

        this.loader.load();
    }

    public FusionLoader getLoader() {
        return this.loader;
    }

    public Path getPath() {
        return this.path;
    }
}