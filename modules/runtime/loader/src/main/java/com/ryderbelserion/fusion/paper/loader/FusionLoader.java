package com.ryderbelserion.fusion.paper.loader;

import com.ryderbelserion.fusion.paper.loader.enums.PlatformType;
import com.ryderbelserion.fusion.paper.loader.exceptions.DependencyException;
import com.ryderbelserion.fusion.paper.loader.interfaces.AbstractFusionLoader;
import com.ryderbelserion.fusion.paper.loader.objects.RemoteDependency;
import com.ryderbelserion.fusion.paper.loader.objects.RemoteRelocator;
import com.ryderbelserion.fusion.paper.loader.objects.RemoteRepository;
import com.ryderbelserion.fusion.paper.loader.objects.artifact.DefaultArtifact;
import com.ryderbelserion.fusion.paper.loader.objects.reflection.types.ClassPathAppender;
import me.lucko.jarrelocator.Relocation;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

@NullMarked
public final class FusionLoader {

    private final List<RemoteRepository> repositories = new ArrayList<>();
    private final List<RemoteDependency> dependencies = new ArrayList<>();

    private final ClassPathAppender pathAppender;
    private final AbstractFusionLoader loader;
    private final PlatformType platformType;
    private final RemoteRelocator relocator;
    private @Nullable final Object plugin;
    private final String userAgent;
    private final Logger logger;
    private final Path path;

    public FusionLoader(final AbstractFusionLoader loader, @Nullable final Object plugin) {
        this.pathAppender = loader.getAppender();
        this.loader = loader;
        this.logger = Logger.getLogger(this.userAgent = this.loader.getUserAgent());
        this.plugin = plugin;

        this.path = this.loader.getCache();
        this.platformType = this.loader.getType();

        this.relocator = new RemoteRelocator();
    }

    public void init() {
        try {
            Files.createDirectories(this.path);
        } catch (final IOException exception) {
            throw new DependencyException("Failed to create folder %s".formatted(this.path));
        }
    }

    public void download() { // download dependencies
        final List<RemoteDependency> dependencies = getDependencies();

        for (final RemoteRepository index : getRepositories()) {
            for (final RemoteDependency dependency : dependencies) {
                final DefaultArtifact artifact = dependency.getArtifact();

                final Path path = this.path.resolve(artifact.getArtifactName());

                if (!Files.exists(path) && index.download(dependency, path, this.userAgent)) {
                    this.logger.info("Path %s has successfully been downloaded!".formatted(path));

                    remapDependency(dependency, path);
                } else {
                    this.logger.info("Path %s already has been downloaded!".formatted(path));
                }

                switch (this.platformType) {
                    case velocity -> {
                        if (this.plugin == null) {
                            this.loader.addClassPath(path);

                            return;
                        }

                        this.loader.addClassPath(this.plugin, path);
                    }

                    case generic, paper -> {
                        try {
                            this.pathAppender.insert(path);
                        } catch (final Throwable exception) {
                            this.logger.severe("Failed to append %s to the class path with reason %s.".formatted(path, exception.getMessage()));
                        }
                    }
                }
            }
        }
    }

    public void load() {
        download(); // download dependencies
    }

    public void addRepository(final RemoteRepository repository) {
        this.repositories.add(repository);
    }

    public List<RemoteRepository> getRepositories() {
        return Collections.unmodifiableList(this.repositories);
    }

    public void addDependency(final RemoteDependency dependency) {
        this.dependencies.add(dependency);
    }

    private Path remapDependency(final RemoteDependency dependency, final Path path) {
        final DefaultArtifact artifact = dependency.getArtifact();
        final String artifactName = artifact.getArtifactName();

        final Path remappedPath = this.path.resolve(artifactName.replaceFirst(".jar", "-remapped.jar"));

        if (Files.exists(remappedPath)) {
            return remappedPath;
        }

        final List<Relocation> rules = new ArrayList<>(artifact.getRelocations());

        if (rules.isEmpty()) {
            return path;
        }

        final Map<String, String> mappings = new HashMap<>();

        for (final Relocation relocation : rules) {
            mappings.put(relocation.getPattern(), relocation.getRelocatedPattern());
        }

        try {
            this.relocator.relocate(path, remappedPath, mappings);

            this.logger.info("Successfully remapped %s to %s!".formatted(path, remappedPath));

            return remappedPath;
        } catch (final IOException exception) {
            exception.printStackTrace();

            return path;
        }
    }

    public List<RemoteDependency> getDependencies() {
        return Collections.unmodifiableList(this.dependencies);
    }

    public Path getPath() {
        return this.path;
    }
}