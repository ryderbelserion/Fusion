package com.ryderbelserion.fusion.paper.loader;

import com.ryderbelserion.fusion.paper.enums.LibraryEnum;
import com.ryderbelserion.fusion.paper.loader.enums.PlatformType;
import com.ryderbelserion.fusion.paper.loader.interfaces.AbstractFusionLoader;
import com.ryderbelserion.fusion.paper.loader.objects.RemoteRepository;
import java.nio.file.Path;

public class LibraryManager implements AbstractFusionLoader {

    private FusionLoader loader;
    private final Path cache;
    private final Path path;
    private final Object plugin;

    public LibraryManager(final Path path, final Object plugin) {
        this.path = path;
        this.cache = this.path.resolve(".libs");

        this.plugin = plugin;
    }

    public void init() {
        this.loader = new FusionLoader(this, this.plugin);

        this.loader.init();

        this.loader.addRepository(RemoteRepository.builder("default", "https://repo.crazycrew.us/releases/", "crazycrew-releases").build());
        this.loader.addRepository(RemoteRepository.builder("lucko", "https://libraries.luckperms.net/", "luckperms").build());

        for (final LibraryEnum index : LibraryEnum.values()) {
            this.loader.addDependency(index.getDependency());
        }

        this.loader.load();
    }

    @Override
    public Path getParent() {
        return this.path;
    }

    @Override
    public Path getCache() {
        return this.cache;
    }

    @Override
    public String getUserAgent() {
        return "fusion";
    }

    @Override
    public PlatformType getType() {
        return PlatformType.paper;
    }
}