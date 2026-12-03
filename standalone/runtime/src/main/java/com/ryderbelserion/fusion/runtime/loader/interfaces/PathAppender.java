package com.ryderbelserion.fusion.runtime.loader.interfaces;

import java.nio.file.Path;

/**
 * Interface which allows access to add URLs to the plugin classpath at runtime.
 */
public interface PathAppender extends AutoCloseable {

    void addPath(final Path path);

    @Override
    default void close() {

    }
}