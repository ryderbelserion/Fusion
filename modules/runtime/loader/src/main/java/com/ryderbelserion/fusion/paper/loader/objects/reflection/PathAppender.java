package com.ryderbelserion.fusion.paper.loader.objects.reflection;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.net.URL;
import java.net.URLClassLoader;

public class PathAppender {

    private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();

    public void append(final URL url) throws Throwable {
        append(url, PathAppender.class.getClassLoader());
    }

    public void append(final URL url, final ClassLoader loader) throws Throwable {
        try {
            append(url, loader, URLClassLoader.class);
        } catch (final Throwable throwable) {
            try {
                final Object ucp = getLoaderUcp(loader);

                append(url, ucp, ucp.getClass());
            } catch (final Throwable fallback) {
                fallback.addSuppressed(throwable);

                throw fallback;
            }
        }
    }

    public void append(final URL url, final Object loader, final Class<?> object) throws Throwable {
        append(url, loader, MethodHandles.privateLookupIn(object, LOOKUP).findVirtual(object, "addURL", MethodType.methodType(void.class, URL.class)));
    }

    public void append(final URL url, final Object loader, final MethodHandle addURL) throws Throwable {
        addURL.invoke(loader, url);
    }

    public static Object getLoaderUcp(final ClassLoader loader) {
        Class<?> object = loader.getClass();

        final String name = object.getName();

        while (object != null && object != Object.class) {
            try {
                final Field field = object.getDeclaredField("ucp");

                return MethodHandles.privateLookupIn(object, LOOKUP).unreflectGetter(field).invoke(loader);
            } catch (final NoSuchFieldException ignored) {
                object = object.getSuperclass();
            } catch (final Throwable throwable) {
                throw new IllegalStateException("Failed to read class path field from %s".formatted(name), throwable);
            }
        }

        throw new NullPointerException("Failed to read class path field from %s".formatted(name));
    }
}