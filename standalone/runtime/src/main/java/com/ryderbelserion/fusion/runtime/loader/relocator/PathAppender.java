package com.ryderbelserion.fusion.runtime.loader.relocator;

import com.ryderbelserion.fusion.runtime.loader.relocator.objects.HardenedClassLoader;
import java.io.Closeable;
import java.io.IOException;
import java.net.URL;

public class PathAppender implements Closeable {

    private final HardenedClassLoader loader;

    public PathAppender(final ClassLoader parent) {
        this.loader = new HardenedClassLoader(parent);
    }

    public PathAppender() {
        this(PathAppender.class.getClassLoader());
    }

    public void append(final URL url) {
        this.loader.addURL(url);
    }

    public ClassLoader getClassLoader() {
        return this.loader;
    }

    public Class<?> loadClass(final String name) throws ClassNotFoundException {
        return this.loader.loadClass(name);
    }

    @Override
    public void close() throws IOException {
        this.loader.close();
    }
}