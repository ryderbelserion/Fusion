package com.ryderbelserion.fusion.runtime;

import com.ryderbelserion.fusion.runtime.exceptions.DependencyException;
import com.ryderbelserion.fusion.runtime.objects.other.RemoteDependency;
import com.ryderbelserion.fusion.runtime.objects.other.RemoteRepository;
import com.ryderbelserion.fusion.runtime.objects.other.artifact.DefaultArtifact;
import org.jspecify.annotations.NullMarked;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.logging.Logger;

@NullMarked
public final class FusionLibrary {

    private final FusionResolver resolver;
    private final String userAgent;
    private final Logger logger;
    private final Path path;

    public FusionLibrary(final Path path, final String userAgent) {
        this.resolver = new FusionResolver();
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

    public void resolve() {
        final List<RemoteDependency> dependencies = this.resolver.getDependencies();

        for (final RemoteRepository index : this.resolver.getRepositories()) {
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

    public FusionResolver getResolver() {
        return this.resolver;
    }

    public Path getPath() {
        return this.path;
    }
}