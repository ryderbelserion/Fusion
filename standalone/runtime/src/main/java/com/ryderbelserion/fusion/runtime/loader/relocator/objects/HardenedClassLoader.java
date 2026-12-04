package com.ryderbelserion.fusion.runtime.loader.relocator.objects;

import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;

public final class HardenedClassLoader extends URLClassLoader {

    static {
        ClassLoader.registerAsParallelCapable();
    }

    public HardenedClassLoader(final ClassLoader parent) {
        super(new URL[0], parent);
    }

    public void addPath(final Path path) {
        addURL(getPath(path));
    }

    private static URL getPath(final Path path) {
        try {
            return path.toUri().toURL();
        } catch (final MalformedURLException exception) {
            throw new RuntimeException(exception);
        }
    }

    @Override
    public void addURL(final URL url) {
        super.addURL(url);
    }
}