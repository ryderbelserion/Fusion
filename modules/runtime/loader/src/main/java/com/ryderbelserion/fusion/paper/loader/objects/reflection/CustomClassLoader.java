package com.ryderbelserion.fusion.paper.loader.objects.reflection;

import com.ryderbelserion.fusion.paper.loader.FusionBootstrap;
import com.ryderbelserion.fusion.paper.loader.exceptions.DependencyException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class CustomClassLoader extends URLClassLoader {

    static {
        ClassLoader.registerAsParallelCapable();
    }

    private List<String> prefixes = null;

    /**
     * Creates a new jar-in-jar class loader.
     *
     * @param classLoader the loader plugin's classloader (setup and created by the platform)
     * @param path the path to the jar-in-jar resource within the loader jar
     * @throws DependencyException if something unexpectedly bad happens
     */
    public CustomClassLoader(final ClassLoader classLoader, final String path) throws DependencyException {
        super(new URL[]{extractJar(classLoader, path)}, classLoader);
    }

    public void insert(final URL url) {
        addURL(url);
    }

    public void setPrefixes(final List<String> prefixes) {
        this.prefixes = prefixes;
    }

    public void delete() {
        final URL[] urls = getURLs();

        if (urls.length == 0) {
            return;
        }

        try {
            Files.deleteIfExists(Paths.get(urls[0].toURI()));
        } catch (final Exception exception) {
            // ignore
        }
    }

    public <T> FusionBootstrap instantiatePlugin(final String bootstrapClass, final Class<T> loaderPluginType, final T loaderPlugin) throws DependencyException {
        Class<? extends FusionBootstrap> plugin;

        try {
            plugin = loadClass(bootstrapClass).asSubclass(FusionBootstrap.class);
        } catch (final ReflectiveOperationException exception) {
            throw new DependencyException("Unable to load bootstrap class", exception);
        }

        Constructor<? extends FusionBootstrap> constructor;

        try {
            constructor = plugin.getConstructor(loaderPluginType);
        } catch (final ReflectiveOperationException exception) {
            throw new DependencyException("Unable to get bootstrap constructor", exception);
        }

        try {
            return constructor.newInstance(loaderPlugin);
        } catch (final ReflectiveOperationException exception) {
            throw new DependencyException("Unable to create bootstrap plugin instance", exception);
        }
    }

    private static URL extractJar(final ClassLoader classLoader, final String path) throws DependencyException {
        // get the jar-in-jar resource
        final URL target = classLoader.getResource(path);

        if (target == null) {
            throw new DependencyException("Could not locate jar-in-jar");
        }

        // create a temporary file
        // on posix systems by default this is only read/writable by the process owner
        Path temporary;

        try {
            temporary = Files.createTempFile(path, ".jar.tmp");
        } catch (final IOException exception) {
            throw new DependencyException("Unable to create a temporary file", exception);
        }

        // mark that the file should be deleted on exit
        temporary.toFile().deleteOnExit();

        // copy the jar-in-jar to the temporary file path
        try (final InputStream inputStream = target.openStream()) {
            Files.copy(inputStream, temporary, StandardCopyOption.REPLACE_EXISTING);
        } catch (final IOException exception) {
            throw new DependencyException("Unable to copy jar-in-jar to temporary path", exception);
        }

        try {
            return temporary.toUri().toURL();
        } catch (final MalformedURLException exception) {
            throw new DependencyException("Unable to get URL from path", exception);
        }
    }

    private boolean shouldLoadFromUrlsFirst(final String name) {
        if (this.prefixes == null) {
            return false;
        }

        for (final String prefix : this.prefixes) {
            if (name.startsWith(prefix)) {
                return true;
            }
        }

        return false;
    }

    @Override
    protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
        if (!shouldLoadFromUrlsFirst(name)) {
            return super.loadClass(name, resolve);
        }

        synchronized (getClassLoadingLock(name)) {
            Class<?> clazz = findLoadedClass(name);
            if (clazz != null) {
                return clazz;
            }

            try {
                clazz = findClass(name);
            } catch (ClassNotFoundException e) {
                clazz = super.loadClass(name, false);
            }
            if (resolve) {
                resolveClass(clazz);
            }
            return clazz;
        }
    }
}