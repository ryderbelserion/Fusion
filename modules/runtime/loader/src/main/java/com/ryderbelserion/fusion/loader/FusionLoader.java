package com.ryderbelserion.fusion.loader;

import com.ryderbelserion.fusion.loader.exceptions.DependencyException;
import com.ryderbelserion.fusion.loader.objects.RemoteDependency;
import com.ryderbelserion.fusion.loader.objects.RemoteRepository;
import com.ryderbelserion.fusion.loader.objects.artifact.DefaultArtifact;
import org.jspecify.annotations.NullMarked;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;

@NullMarked
public final class FusionLoader {

    private final List<RemoteRepository> repositories = new ArrayList<>();
    private final List<RemoteDependency> dependencies = new ArrayList<>();

    private final String userAgent;
    private final Logger logger;
    private final Path path;

    public FusionLoader(final Path path, final String userAgent) {
        this.path = path.resolve(".libs");
        this.logger = Logger.getLogger(userAgent);
        this.userAgent = userAgent;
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

                final Path path = artifact.getPath();

                if (Files.exists(path)) {
                    this.logger.info("Path %s already has been downloaded!".formatted(path));

                    continue;
                }

                if (index.download(dependency, this.userAgent)) {
                    this.logger.info("Path %s has successfully been downloaded!".formatted(path));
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

    public List<RemoteDependency> getDependencies() {
        return Collections.unmodifiableList(this.dependencies);
    }

    public Path getPath() {
        return this.path;
    }
}