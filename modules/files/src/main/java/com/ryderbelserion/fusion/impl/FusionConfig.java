package com.ryderbelserion.fusion.impl;

import com.ryderbelserion.fusion.config.ConfigBuilder;
import com.ryderbelserion.fusion.config.properties.PropertyManager;
import com.ryderbelserion.fusion.impl.keys.RootKeys;
import com.ryderbelserion.fusion.impl.objects.ConfigProvider;
import org.spongepowered.configurate.loader.HeaderMode;
import org.spongepowered.configurate.yaml.enums.NodeStyle;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FusionConfig {

    private final Path path;

    public FusionConfig(final Path path) {
        this.path = path;
    }

    private PropertyManager config;

    public void build() {
        if (Files.notExists(this.path)) {
            try {
                Files.createDirectory(this.path);
            } catch (final IOException exception) {
                exception.printStackTrace();
            }
        }

        this.config = ConfigBuilder.withYamlPath(this.path.resolve("fusion.yml")).configuration(RootKeys.class).withHeaderMode(HeaderMode.PRESERVE).withIndent(1).withNodeStyle(NodeStyle.BLOCK).create();

        ConfigProvider.register(this);
    }

    public void reload() {
        this.config.reload();
    }

    public final PropertyManager getConfig() {
        return this.config;
    }
}