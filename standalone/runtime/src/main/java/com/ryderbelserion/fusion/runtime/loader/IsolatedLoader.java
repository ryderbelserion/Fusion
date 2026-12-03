package com.ryderbelserion.fusion.runtime.loader;

import com.ryderbelserion.fusion.runtime.exceptions.DependencyException;
import org.jspecify.annotations.NullMarked;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;

@NullMarked
public class IsolatedLoader extends URLClassLoader {

    static {
        ClassLoader.registerAsParallelCapable();
    }

    public IsolatedLoader(final Path jar, final ClassLoader loader) {
        super(new URL[]{extract(jar)}, loader);
    }

    public void addPath(final Path path) throws MalformedURLException {
        addURL(path.toUri().toURL());
    }

    private static URL extract(final Path jar) {
        try {
            return jar.toUri().toURL();
        } catch (final MalformedURLException exception) {
            throw new DependencyException("Failed to get url from the path %s".formatted(jar), exception);
        }
    }
}