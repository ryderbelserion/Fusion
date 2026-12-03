package com.ryderbelserion.fusion.runtime.loader;

import com.ryderbelserion.fusion.runtime.exceptions.DependencyException;
import com.ryderbelserion.fusion.runtime.loader.interfaces.PathAppender;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;

public class ClassAppender implements PathAppender {

    private final IsolatedLoader loader;

    public ClassAppender(final ClassLoader classLoader) {
        if (!(classLoader instanceof IsolatedLoader jarLoader)) {
            throw new DependencyException("Loader is not an instance of PathAppender.");
        }

        this.loader = jarLoader;
    }

    @Override
    public void addPath(final Path path) {
        try {
            this.loader.addPath(path);
        } catch (final MalformedURLException exception) {
            throw new RuntimeException(exception);
        }
    }

    @Override
    public void close() {
        try {
            this.loader.close();
        } catch (final IOException exception) {
            exception.printStackTrace();
        }
    }
}