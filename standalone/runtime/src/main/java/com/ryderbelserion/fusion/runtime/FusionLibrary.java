package com.ryderbelserion.fusion.runtime;

import com.ryderbelserion.fusion.runtime.exceptions.DependencyException;
import com.ryderbelserion.fusion.runtime.loader.IsolatedLoader;
import com.ryderbelserion.fusion.runtime.objects.other.RemoteDependency;
import com.ryderbelserion.fusion.runtime.objects.other.RemoteRepository;
import com.ryderbelserion.fusion.runtime.objects.other.artifact.DefaultArtifact;
import org.jspecify.annotations.NullMarked;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

@NullMarked
public final class FusionLibrary {

    //private final Map<RemoteDependency, IsolatedLoader> loaders = new HashMap<>();
    private final Map<Path, RemoteDependency> loaded = new HashMap<>();

    private final List<RemoteRepository> repositories = new ArrayList<>();
    private final List<RemoteDependency> dependencies = new ArrayList<>();

    private final IsolatedLoader loader;
    private final String userAgent;
    private final Logger logger;
    private final Path path;

    public FusionLibrary(final Path path, final String userAgent) {
        this.path = path.resolve(".libs");
        this.logger = Logger.getLogger(userAgent);
        this.userAgent = userAgent;

        this.loader = new IsolatedLoader(path, getClass().getClassLoader());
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

        final List<RemoteDependency> dependencies = getDependencies();

        for (final RemoteDependency dependency : dependencies) {
            final DefaultArtifact artifact = dependency.getArtifact();
            final Path path = artifact.getPath();

            if (this.loaded.containsKey(path)) {
                continue;
            }

            this.loaded.put(path, dependency);

            try {
                this.loader.addPath(path);
            } catch (MalformedURLException exception) {
                exception.printStackTrace();
            }
        }
    }

    public void addRepository(final RemoteRepository repository) {
        this.repositories.add(repository);
    }

    public void addDependency(final RemoteDependency dependency) {
        this.dependencies.add(dependency);
    }

    public List<RemoteRepository> getRepositories() {
        return this.repositories;
    }

    public List<RemoteDependency> getDependencies() {
        return this.dependencies;
    }

    public Path getPath() {
        return this.path;
    }
}