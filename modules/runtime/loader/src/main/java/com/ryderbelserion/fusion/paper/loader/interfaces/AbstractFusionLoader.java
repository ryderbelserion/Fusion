package com.ryderbelserion.fusion.paper.loader.interfaces;

import com.ryderbelserion.fusion.paper.loader.enums.PlatformType;
import java.nio.file.Path;

public interface AbstractFusionLoader {

    default void addClassPath(final Object plugin, final Path path) {

    }

    default void addClassPath(final Path path) {
        addClassPath(this, path);
    }

    Path getParent();

    Path getCache();

    String getUserAgent();

    PlatformType getType();

}