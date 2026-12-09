package com.ryderbelserion.fusion.files.interfaces;

import com.ryderbelserion.fusion.config.properties.PropertyManager;
import com.ryderbelserion.fusion.files.enums.FileAction;
import com.ryderbelserion.fusion.files.enums.FileType;
import com.ryderbelserion.fusion.files.exceptions.CustomException;
import com.ryderbelserion.fusion.files.types.LogCustomFile;
import com.ryderbelserion.fusion.files.types.YamlCustomFile;
import com.ryderbelserion.fusion.impl.FusionConfig;
import com.ryderbelserion.fusion.impl.keys.RootKeys;
import com.ryderbelserion.fusion.impl.objects.ConfigProvider;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

@NullMarked
public abstract class AbstractFileManager {

    protected final FusionConfig provider = ConfigProvider.api();

    protected final PropertyManager config = this.provider.getConfig();

    public abstract AbstractFileManager addFolder(final Path folder, final String jarFolder, final FileType fileType, final Consumer<AbstractCustomFile<?, ?>> consumer);

    public AbstractFileManager addFolder(final Path folder, final String jarFolder, final FileType fileType) {
        return addFolder(folder, jarFolder, fileType, consumer -> consumer.addAction(FileAction.EXTRACT_FOLDER));
    }

    public abstract AbstractFileManager addFile(final Path path, final String jarFolder, final FileType fileType, final Consumer<AbstractCustomFile<?, ?>> consumer);

    public AbstractFileManager addFile(final Path path, final String jarFolder, final FileType fileType) {
        return addFile(path, jarFolder, fileType, consumer -> consumer.addAction(FileAction.EXTRACT_FILE));
    }

    public AbstractFileManager addFolder(final Path folder, final FileType fileType, final Consumer<AbstractCustomFile<?, ?>> consumer) {
        return addFolder(folder, "", fileType, consumer);
    }

    public AbstractFileManager addFolder(final Path folder, final FileType fileType) {
        return addFolder(folder, fileType, consumer -> consumer.addAction(FileAction.EXTRACT_FOLDER));
    }

    public AbstractFileManager addFile(final Path path, final FileType fileType, final Consumer<AbstractCustomFile<?, ?>> consumer) {
        return addFile(path, "", fileType, consumer);
    }

    public AbstractFileManager addFile(final Path path, final FileType fileType) {
        return addFile(path, fileType, consumer -> consumer.addAction(FileAction.EXTRACT_FILE));
    }

    public abstract AbstractFileManager addFile(final Path path, final AbstractCustomFile<?, ?> customFile);

    public abstract AbstractFileManager removeFile(final Path path);

    public abstract AbstractFileManager reloadFile(final Path path);

    public abstract AbstractFileManager saveFile(final Path path);

    public abstract AbstractFileManager purge();

    public abstract AbstractFileManager refresh(final boolean save);

    public abstract boolean hasFile(final Path path);

    public abstract <V extends AbstractCustomFile<?, ?>> Optional<V> getFile(final Path path);

    public abstract Map<Path, AbstractCustomFile<?, ?>> getFiles();

    public abstract YamlCustomFile buildYamlFile(final Path path);

    public abstract LogCustomFile buildLogFile(final Path path);

    public Optional<YamlCustomFile> getYamlFile(final Path path) {
        return getFile(path);
    }

    public Optional<LogCustomFile> getLogFile(final Path path) {
        return getFile(path);
    }

    public abstract Optional<JarEntry> getEntry(final JarFile jarFile, final Predicate<? super JarEntry> predicate);

    public abstract AbstractFileManager extractFile(final String input, final Predicate<? super JarEntry> predicate);

    public abstract AbstractFileManager extractFile(final String input, final Path output);

    public final AbstractFileManager extractFile(final String input) {
        return extractFile(input, entry -> entry.getName().equalsIgnoreCase(input));
    }

    public abstract AbstractFileManager extractFolder(final String folder, final String jarFolder, final FileType fileType, final Path output);

    public final AbstractFileManager extractFolder(final String folder, final FileType fileType, final Path output) {
        return extractFolder(folder, "", fileType, output);
    }

    public final String parseFolder(final String name, final String jarFolder) {
        return jarFolder.isBlank() ? name : name.replace("%s%s".formatted(jarFolder, "/"), "");
    }

    public abstract AbstractFileManager compressFolder(final Path path, final String content);

    public abstract AbstractFileManager compressFile(final Path path, @Nullable final Path folder, final String content);
    
    public abstract int getDirectorySize(final Path path, final String extension);

    public abstract AbstractFileManager writeFile(final Path path, final String content);
    
    public AbstractFileManager compressFile(final Path path, final String content) {
        return compressFile(path, null, content);
    }

    public AbstractFileManager compressFile(final Path path, final Path folder) {
        return compressFile(path, folder, "");
    }

    public AbstractFileManager compressFile(final Path path) {
        return compressFile(path, null, "");
    }

    public final List<String> getFileByNames(final String folder, final Path path, final String extension, final int depth, final boolean removeExtension) {
        final List<Path> files = getFilesByPath(folder.isEmpty() ? path : path.resolve(folder), List.of(extension), depth);

        final List<String> names = new ArrayList<>();

        for (final Path key : files) {
            final String fileName = key.getFileName().toString();

            if (!fileName.endsWith(extension)) continue;

            names.add(removeExtension ? fileName.replace(extension, "") : fileName);
        }

        return names;
    }

    public final List<Path> getFilesByPath(final Path path, final List<String> extensions, final int depth) {
        final List<Path> files = new ArrayList<>();

        if (Files.notExists(path) || !Files.isDirectory(path)) return new ArrayList<>();

        try {
            Files.walkFileTree(path, new HashSet<>(), Math.max(depth, 1), new SimpleFileVisitor<>() {
                @Override
                public FileVisitResult visitFile(final Path path, final BasicFileAttributes attributes) {
                    final String fileName = path.getFileName().toString();

                    extensions.forEach(extension -> {
                        if (fileName.endsWith(extension)) files.add(path);
                    });

                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (final IOException exception) {
            throw new CustomException("Failed to get a list of files.", exception);
        }

        return files;
    }

    public final List<Path> getFilesByPath(final Path path, final List<String> extensions) {
        return getFilesByPath(path, extensions, this.config.getProperty(RootKeys.recursion_depth));
    }

    public List<Path> getFilesByPath(final Path path, final String extension) {
        return getFilesByPath(path, List.of(extension), this.config.getProperty(RootKeys.recursion_depth));
    }

    protected String asString(final Path path, final String content) {
        final StringBuilder builder = new StringBuilder();

        builder.append(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));

        if (!content.isEmpty()) builder.append(content);

        return builder.append("-").append(getDirectorySize(path, ".gz")).append(".gz").toString();
    }
}