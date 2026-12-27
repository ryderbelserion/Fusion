package com.ryderbelserion.fusion.core;

import com.ryderbelserion.fusion.api.FusionApi;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.api.FusionProvider;
import com.ryderbelserion.fusion.config.properties.PropertyManager;
import com.ryderbelserion.fusion.config.properties.interfaces.AbstractPropertyHolder;
import com.ryderbelserion.fusion.core.permissions.PermissionContext;
import com.ryderbelserion.fusion.core.registry.locale.MessageRegistry;
import com.ryderbelserion.fusion.core.registry.mods.ModRegistry;
import com.ryderbelserion.fusion.core.utils.StringUtils;
import com.ryderbelserion.fusion.files.FileManager;
import com.ryderbelserion.fusion.files.enums.FileType;
import com.ryderbelserion.fusion.impl.FusionConfig;
import com.ryderbelserion.fusion.impl.keys.RootKeys;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jspecify.annotations.NullMarked;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@NullMarked
public abstract class FusionCore<S> extends FusionApi<S, Component, FileManager> {

    protected final MessageRegistry messageRegistry;
    protected final ModRegistry modRegistry;
    protected final FileManager fileManager;
    protected final PropertyManager config;
    protected final FusionConfig provider;
    protected final String namespace;
    protected final Path path;

    @SafeVarargs
    public FusionCore(final Path path, final String namespace, final Class<? extends AbstractPropertyHolder>... properties) {
        this.messageRegistry = new MessageRegistry(this, FusionKey.key(namespace.toLowerCase(), "default"));
        this.modRegistry = new ModRegistry();
        this.namespace = namespace;

        this.provider = new FusionConfig(this.path = path);
        this.provider.build(properties);

        this.config = this.provider.getConfig();

        this.fileManager = new FileManager(this.path);
    }

    public void registerPermission(final PermissionContext context) {

    }

    public List<String> convertList(final List<String> messages, final boolean isMessage) {
        return messages;
    }

    public String convert(final List<String> messages, final boolean isMessage) {
        return StringUtils.toString(messages);
    }

    public String convert(final String message, final boolean isMessage) {
        return message;
    }

    public abstract boolean isModReady(final FusionKey key);

    public abstract boolean isModReady(final String key);

    public String getNamespace() {
        return this.namespace;
    }

    @Override
    public FusionCore<S> init() {
        FusionProvider.register(this);

        this.modRegistry.init();

        return this;
    }

    @Override
    public FusionCore<S> post() {
        return this;
    }

    @Override
    public FusionCore<S> reload() {
        this.provider.reload();

        return this;
    }

    @Override
    public final Component asComponent(
            final String message,
            final Map<String, String> placeholders,
            final TagResolver... tags
    ) {
        final List<TagResolver> resolvers = new ArrayList<>(Arrays.asList(tags));

        resolvers.add(TagResolver.standard());

        final MiniMessage builder = MiniMessage.builder()
                .tags(TagResolver.builder().resolvers(resolvers).build())
                .build();

        return builder.deserialize(replacePlaceholders(message, placeholders)).decorationIfAbsent(TextDecoration.ITALIC, TextDecoration.State.FALSE);
    }

    @Override
    public void extractFolder(final String input, final String jarFolder, final FileType fileType, final Path path) {
        this.fileManager.extractFolder(input, jarFolder, fileType, path);
    }

    @Override
    public void extractFile(final String input, final Path path) {
        this.fileManager.extractFile(input, path);
    }

    @Override
    public void extractFile(final String input) {
        this.fileManager.extractFile(input);
    }

    @Override
    public final List<String> getFilesByName(
            final String folder,
            final Path path,
            final String extension,
            final int depth,
            final boolean removeExtension
    ) {
        return this.fileManager.getFileByNames(folder, path, extension, depth, removeExtension);
    }

    @Override
    public final List<Path> getFilesByPath(
            final Path path,
            final List<String> extensions
    ) {
        return this.fileManager.getFilesByPath(path, extensions, getDepth());
    }

    @Override
    public final String replacePlaceholders(final String message, final Map<String, String> placeholders) {
        String safeMessage = message;

        if (!placeholders.isEmpty()) {
            for (final Map.Entry<String, String> key : placeholders.entrySet()) {
                if (key == null) continue;

                final String placeholder = key.getKey();

                if (placeholder.isEmpty()) continue;

                final String value = key.getValue();

                if (value.isEmpty()) continue;

                safeMessage = safeMessage.replace(placeholder, value).replace(placeholder.toLowerCase(), value);
            }
        }

        return safeMessage;
    }

    @Override
    public void deleteDirectory(final Path path) throws IOException {
        if (!Files.exists(path) || !Files.isDirectory(path)) return;

        try (final DirectoryStream<Path> contents = Files.newDirectoryStream(path)) {
            for (final Path entry : contents) {
                if (Files.isDirectory(entry)) {
                    deleteDirectory(entry);

                    continue;
                }

                Files.delete(entry);
            }
        }

        Files.deleteIfExists(path);
    }

    @Override
    public final Path getDataPath() {
        return this.path;
    }

    public final ModRegistry getModRegistry() {
        return this.modRegistry;
    }

    @Override
    public final MessageRegistry getMessageRegistry() {
        return this.messageRegistry;
    }

    @Override
    public final FileManager getFileRegistry() {
        return this.fileManager;
    }

    @Override
    public final String getNumberFormat() {
        return this.config.getProperty(RootKeys.number_format);
    }

    @Override
    public final String getItemsPlugin() {
        return this.config.getProperty(RootKeys.custom_items_plugin);
    }

    @Override
    public final String getRounding() {
        return this.config.getProperty(RootKeys.rounding);
    }

    @Override
    public final boolean isVerbose() {
        return this.config.getProperty(RootKeys.is_verbose);
    }

    @Override
    public final int getDepth() {
        return this.config.getProperty(RootKeys.recursion_depth);
    }
}