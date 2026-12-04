package com.ryderbelserion.fusion.loader.interfaces;

import com.ryderbelserion.fusion.loader.enums.PlatformType;
import java.nio.file.Path;

public interface AbstractFusionLoader {

    default void addClassPath(final Path path) {

    }

    Path getCache();

    String getUserAgent();

    PlatformType getType();

}