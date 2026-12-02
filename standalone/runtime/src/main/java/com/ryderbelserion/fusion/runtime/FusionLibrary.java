package com.ryderbelserion.fusion.runtime;

import com.ryderbelserion.fusion.runtime.objects.FusionResolver;
import com.ryderbelserion.fusion.runtime.objects.other.RemoteDependency;
import com.ryderbelserion.fusion.runtime.objects.other.RemoteRepository;
import org.jspecify.annotations.NullMarked;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@NullMarked
public final class FusionLibrary {

    private final FusionResolver resolver;
    private final Path path;

    public FusionLibrary(final Path path) {
        this.resolver = new FusionResolver();
        this.path = path.resolve(".libs");
    }

    public void init() {
        try {
            Files.createDirectories(this.path);
        } catch (final IOException exception) {
            exception.printStackTrace();
        }
    }

    public void resolve() {
        final List<RemoteDependency> dependencies = this.resolver.getDependencies();

        for (final RemoteRepository index : this.resolver.getRepositories()) {
            for (final RemoteDependency dependency : dependencies) {
                final Path path = this.path.resolve(dependency.getArtifact().getArtifactName());

                if (Files.exists(path)) {
                    continue;
                }

                try {
                    final byte[] bytes = index.download(dependency, "fusion");

                    Files.write(path, bytes);
                } catch (final Exception exception) {
                    throw new RuntimeException(exception);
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