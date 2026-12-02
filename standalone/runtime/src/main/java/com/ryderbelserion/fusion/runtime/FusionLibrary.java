package com.ryderbelserion.fusion.runtime;

import com.ryderbelserion.fusion.runtime.exceptions.DependencyException;
import com.ryderbelserion.fusion.runtime.objects.FusionResolver;
import com.ryderbelserion.fusion.runtime.objects.other.RemoteDependency;
import com.ryderbelserion.fusion.runtime.objects.other.RemoteRepository;
import com.ryderbelserion.fusion.runtime.objects.other.artifact.DefaultArtifact;
import org.jspecify.annotations.NullMarked;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HexFormat;
import java.util.List;

@NullMarked
public final class FusionLibrary {

    private final FusionResolver resolver;
    private final String userAgent;
    private final Path path;

    public FusionLibrary(final Path path, final String userAgent) {
        this.resolver = new FusionResolver();
        this.path = path.resolve(".libs");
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

                final Path path = this.path.resolve(artifact.getArtifactName());

                if (Files.exists(path)) {
                    continue;
                }

                try {
                    final byte[] bytes = index.download(dependency, this.userAgent);

                    final byte[] hash = artifact.createDigest().digest(bytes);

                    if (!artifact.isValid(hash)) {
                        final HexFormat hex = HexFormat.of();

                        throw new DependencyException("Checksum mismatch for %s: expected %s, got %s (%d bytes)".formatted(
                                dependency, hex.formatHex(artifact.getChecksum()), hex.formatHex(hash), bytes.length));
                    }

                    Files.write(path, bytes);
                } catch (final Exception exception) {
                    throw new DependencyException("Failed to write to %s with reason %s".formatted(path, exception.getMessage()));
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