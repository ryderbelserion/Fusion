package com.ryderbelserion.fusion.addons.utils;

import org.jspecify.annotations.NullMarked;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Properties;
import java.util.function.Predicate;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

@NullMarked
public class FileUtils {

    public static List<Path> getFiles(final Path path, final List<String> extensions, final int depth) {
        final List<Path> files = new ArrayList<>();

        if (Files.isDirectory(path)) { // check if resolved path is a folder to loop through!
            try {
                Files.walkFileTree(path, new HashSet<>(), Math.max(depth, 1), new SimpleFileVisitor<>() {
                    @Override
                    public FileVisitResult visitFile(final Path path, final BasicFileAttributes attributes) {
                        final String name = path.getFileName().toString();

                        extensions.forEach(extension -> {
                            if (name.endsWith(extension)) {
                                files.add(path);
                            }
                        });

                        return FileVisitResult.CONTINUE;
                    }
                });
            } catch (final IOException exception) {
                throw new IllegalStateException("Failed to get a list of files", exception);
            }
        }

        return files;
    }

    public static Optional<JarEntry> getEntry(final JarFile jarFile, final Predicate<? super JarEntry> predicate) {
        JarEntry target = null;

        for (final JarEntry entry : Collections.list(jarFile.entries())) {
            final String entryName = entry.getName();

            if (entryName.endsWith(".class") || entryName.startsWith("META-INF") || entry.isDirectory()) continue;

            if (!predicate.test(entry)) continue;

            target = entry;

            break;
        }

        return Optional.ofNullable(target);
    }

    public static Properties getProperties(final Path path) {
        final Properties properties = new Properties();

        try (final JarFile jarFile = new JarFile(path.toFile())) {
            getEntry(jarFile, entry -> entry.getName().equalsIgnoreCase("addon.properties")).ifPresent(entry -> {
                try (final InputStream input = jarFile.getInputStream(entry)) {
                    properties.load(input);
                } catch (final IOException exception) {
                    exception.printStackTrace();
                }
            });
        } catch (final IOException exception) {
            exception.printStackTrace();
        }

        return properties;
    }
}