package com.ryderbelserion.fusion.loader;

import com.ryderbelserion.fusion.loader.enums.LibraryEnum;
import com.ryderbelserion.fusion.runtime.FusionRuntime;
import com.ryderbelserion.fusion.runtime.objects.FusionResolver;
import com.ryderbelserion.fusion.runtime.objects.other.RemoteRepository;
import java.nio.file.Path;

public class LibraryImpl {

    private final FusionRuntime fusionRuntime;

    public LibraryImpl(final Path path) {
        this.fusionRuntime = new FusionRuntime(path);
    }

    public void init() {
        this.fusionRuntime.init();

        final FusionResolver resolver = new FusionResolver();

        resolver.addRepository(RemoteRepository.builder("default", "https://repo.papermc.io/repository/maven-public/", "paper").build());

        for (final LibraryEnum index : LibraryEnum.values()) {
            resolver.addDependency(index.getDependency());
        }
    }
}