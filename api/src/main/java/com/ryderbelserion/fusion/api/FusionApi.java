package com.ryderbelserion.fusion.api;

import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.api.interfaces.locale.AbstractMessageRegistry;
import com.ryderbelserion.fusion.files.enums.FileType;
import com.ryderbelserion.fusion.files.interfaces.AbstractFileManager;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jspecify.annotations.NullMarked;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

@NullMarked
public abstract class FusionApi<S, C, I extends AbstractFileManager> {

    public abstract void extractFolder(final String input, final String jarFolder, final FileType fileType, final Path path);

    public abstract void extractFile(final String input, final Path path);

    public abstract void extractFile(final String input);

    public abstract List<Path> getFilesByPath(
            final Path path,
            final List<String> extensions
    );

    public List<Path> getFilesByPath(
            final Path path,
            final String extensions
    ) {
        return getFilesByPath(path, List.of(extensions));
    }

    public abstract List<String> getFilesByName(
            final String folder,
            final Path path,
            final String extension,
            final int depth,
            final boolean removeExtension
    );

    public List<String> getFilesByName(
            final String folder,
            final Path path,
            final String extension,
            final boolean removeExtension
    ) {
        return getFilesByName(folder, path, extension, getDepth(), removeExtension);
    }

    public abstract String replacePlaceholders(final String message, final Map<String, String> placeholders);

    public String papi(final S sender, final String message) {
        return message;
    }

    public abstract void deleteDirectory(final Path path) throws IOException;

    public abstract Path getDataPath();

    public abstract boolean isVerbose();

    public abstract FusionApi init();

    public abstract FusionApi post();

    public abstract FusionApi reload();

    public abstract String getItemsPlugin();

    public abstract String getNumberFormat();

    public abstract String getRounding();

    public abstract int getDepth();

    public abstract AbstractMessageRegistry getMessageRegistry();

    public abstract I getFileRegistry();

    public abstract void log(
            final boolean isVerbose,
            final Level level,
            final String message,
            final Exception exception,
            final Object... args
    );

    public void log(
            final Level level,
            final String message,
            final Exception exception,
            final Object... args
    ) {
        log(isVerbose(), level, message, exception, args);
    }

    public abstract void log(
            final boolean isVerbose,
            final Level level,
            final String message,
            final Object... args
    );

    public void log(
            final Level level,
            final String message,
            final Object... args
    ) {
        log(isVerbose(), level, message, args);
    }

    public abstract C asComponent(
            final String message,
            final Map<String, String> placeholders,
            final TagResolver... tags
    );

    public C asComponent(
            final S sender,
            final String message,
            final Map<String, String> placeholders,
            final TagResolver... tags
    ) {
        return asComponent(papi(sender, replacePlaceholders(message, placeholders)), Map.of(), tags);
    }

    public C asComponent(
            final S audience,
            final String message
    ) {
        return asComponent(audience, message, Map.of());
    }

    public C asComponent(
            final String message
    ) {
        return asComponent(message, Map.of());
    }

    public String parse(
            final S sender,
            final String message,
            final Map<String, String> placeholders
    ) {
        return replacePlaceholders(papi(sender, message), placeholders);
    }

    public String parse(
            final S sender,
            final String message
    ) {
        return parse(sender, message, Map.of());
    }
}