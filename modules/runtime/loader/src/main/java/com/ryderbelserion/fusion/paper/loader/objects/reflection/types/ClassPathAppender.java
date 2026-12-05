package com.ryderbelserion.fusion.paper.loader.objects.reflection.types;

import java.nio.file.Path;

public interface ClassPathAppender extends AutoCloseable {

    void insert(final Path path);

    @Override
    default void close() {

    }
}