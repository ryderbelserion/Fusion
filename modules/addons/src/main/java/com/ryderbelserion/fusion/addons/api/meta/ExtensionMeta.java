package com.ryderbelserion.fusion.addons.api.meta;

import com.ryderbelserion.fusion.addons.api.interfaces.AbstractExtensionMeta;
import com.ryderbelserion.fusion.addons.utils.FileUtils;
import org.jspecify.annotations.NonNull;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;
import org.tinylog.configuration.Configuration;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class ExtensionMeta implements AbstractExtensionMeta {

    protected String version;
    protected String main;
    protected String name;

    protected String level;
    protected String format;

    protected Path parent;
    protected Path path;

    public void init(@NonNull final Path parent, @NonNull final Path path) {
        this.parent = parent;
        this.path = path;

        final Properties properties = FileUtils.getProperties(this.path);

        this.version = properties.getProperty("version", "N/A");
        this.main = properties.getProperty("main", "N/A");
        this.name = properties.getProperty("name", "");
        this.level = properties.getProperty("level", "info");
        this.format = properties.getProperty("format", "[{date: HH:mm:ss} {level}] [%s thread/{file}]: {message}").formatted(this.name);

        final String fileName = this.path.getFileName().toString();

        if (this.main.isEmpty() || this.main.equals("N/A")) {
            throw new IllegalStateException("Extension group cannot be empty for %s.".formatted(fileName));
        }

        if (this.name.isEmpty()) {
            throw new IllegalStateException("Extension name cannot be empty for %s.".formatted(fileName));
        }

        final String lowercase = this.name.toLowerCase();

        Configuration.set("writer%s".formatted(lowercase), "console");
        Configuration.set("writer%s.tag".formatted(lowercase), lowercase);
        Configuration.set("writer%s.level".formatted(lowercase), this.level);
        Configuration.set("writer%s.format".formatted(lowercase), this.format);
    }

    public void copy(@NonNull final ExtensionMeta meta) {
        this.parent = meta.getParentDirectory();
        this.version = meta.getVersion();
        this.main = meta.getMainClass();
        this.name = meta.getName();
    }

    public void post() {
        info("Loading the extension {}.", this.name);

        this.path = this.parent.resolve(this.name);

        if (!Files.exists(this.path)) {
            try {
                Files.createDirectory(this.path);
            } catch (final IOException ignored) {
                warn("Failed to create directory %s.", this.path);
            }
        }
    }

    @Override
    public void info(final String message, final Object... params) {
        getLogger().info(message, params);
    }

    @Override
    public void warn(final String message, final Object... params) {
        getLogger().warn(message, params);
    }

    @Override
    public void error(final String message, final Object... params) {
        getLogger().error(message, params);
    }

    @Override
    public Path getParentDirectory() {
        return this.parent;
    }

    @Override
    public Path getDataDirectory() {
        return this.path;
    }

    @Override
    public TaggedLogger getLogger() {
        return Logger.tag(this.name.toLowerCase());
    }

    @Override
    public String getMainClass() {
        return this.main;
    }

    @Override
    public String getVersion() {
        return this.version;
    }

    @Override
    public String getName() {
        return this.name;
    }
}