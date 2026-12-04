package com.ryderbelserion.fusion.runtime;

import com.ryderbelserion.fusion.runtime.loader.relocator.PathAppender;
import org.jspecify.annotations.NullMarked;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Stream;

@NullMarked
public final class FusionLibrary {

    private final Logger logger;
    private final Path path;

    private final PathAppender appender;

    public FusionLibrary(final ClassLoader parent, final Path path, final String userAgent) {
        this.path = path.resolve(".libs");
        this.logger = Logger.getLogger(userAgent);

        this.appender = new PathAppender(parent);
    }

    public void init() {

    }

    public void load() {
        try (final Stream<Path> paths = Files.list(this.path)) {
            final List<Path> values = paths.toList();

            for (final Path path : values) {
                try {
                    this.appender.append(path.toUri().toURL());
                } catch (Throwable e) {
                    throw new RuntimeException(e);
                }
            }
        } catch (final IOException exception) {
            exception.printStackTrace();
        }
    }

    public Path getPath() {
        return this.path;
    }
}