package com.ryderbelserion.fusion.paper.loader.objects.reflection;

import com.ryderbelserion.fusion.paper.loader.exceptions.DependencyException;
import com.ryderbelserion.fusion.paper.loader.objects.reflection.types.ClassPathAppender;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;

public class CustomPathAppender implements ClassPathAppender {

    private final CustomClassLoader classLoader;

    public CustomPathAppender(final ClassLoader classLoader) {
        if (!(classLoader instanceof CustomClassLoader customClassLoader)) {
            throw new DependencyException("Loader is not a custom class loader: %s".formatted(classLoader.getClass().getName()));
        }

        this.classLoader = customClassLoader;
    }

    @Override
    public void insert(Path path) {
        try {
            this.classLoader.insert(path.toUri().toURL());
        } catch (final MalformedURLException exception) {
            throw new RuntimeException(exception);
        }
    }

    @Override
    public void close() {
        this.classLoader.delete();

        try {
            this.classLoader.close();
        } catch (final IOException exception) {
            exception.printStackTrace();
        }
    }
}