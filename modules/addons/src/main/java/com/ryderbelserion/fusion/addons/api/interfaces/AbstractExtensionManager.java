package com.ryderbelserion.fusion.addons.api.interfaces;

import com.ryderbelserion.fusion.addons.api.Extension;
import com.ryderbelserion.fusion.addons.exceptions.InvalidExtensionException;
import org.jspecify.annotations.NullMarked;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;

@NullMarked
public interface AbstractExtensionManager {

    void init(final int depth);

    void loadExtension(final Path path) throws IOException, InvalidExtensionException;

    void disableExtension(final Extension extension);

    void reloadExtension(final Extension extension);

    boolean isExtensionEnabled(final String name);

    Optional<Extension> getExtension(final String name);

    void reload();

    void purge();

    void info(final String message, final Object... params);

    void warn(final String message, final Object... params);

    void error(final String message, final Object... params);

    int getLoadedExtensionCount();

    Map<String, Extension> getExtensions();
}