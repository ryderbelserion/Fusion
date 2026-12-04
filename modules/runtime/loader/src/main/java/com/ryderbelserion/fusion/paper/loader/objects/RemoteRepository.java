package com.ryderbelserion.fusion.paper.loader.objects;

import com.ryderbelserion.fusion.paper.loader.exceptions.DependencyException;
import com.ryderbelserion.fusion.paper.loader.objects.artifact.DefaultArtifact;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.HexFormat;
import java.util.logging.Logger;

public class RemoteRepository {

    private final HttpClient client = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.ALWAYS)
            .build();

    private final String scope;
    private final String url;
    private final String id;

    public RemoteRepository(final String scope, final String url, final String id) {
        this.scope = scope;
        this.url = url;
        this.id = id;
    }

    public boolean download(final RemoteDependency dependency, final String userAgent) {
        final DefaultArtifact artifact = dependency.getArtifact();
        final Logger logger = Logger.getLogger(userAgent);
        final Path path = artifact.getPath();

        final HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(this.url + artifact.getArtifactUrl()))
                .header("User-Agent", userAgent)
                .timeout(Duration.ofSeconds(5))
                .build();

        return this.client.sendAsync(request, HttpResponse.BodyHandlers.ofByteArray()).thenApply(arg -> {
            if (arg.statusCode() != 200) {
                logger.warning("Failed to resolve response for %s with error code %s, Continuing until we find the dependency!".formatted(artifact.getArtifactName(), arg.statusCode()));

                return false;
            }

            final byte[] body = arg.body();
            final byte[] digested = artifact.createDigest().digest(body);

            if (!artifact.isValid(digested)) {
                final HexFormat formatter = HexFormat.of();

                logger.warning("Checksum mismatch for %s: expected %s, got %s (%d bytes)".formatted(artifact.getArtifactName(), formatter.formatHex(artifact.getChecksum()), formatter.formatHex(digested), body.length));

                return false;
            }

            try {
                Files.write(path, body);

                return true;
            } catch (final IOException exception) {
                throw new DependencyException("Failed to write %s to %s".formatted(body, path), exception);
            }
        }).join();
    }

    public String getScope() {
        return this.scope;
    }

    public String getUrl() {
        return this.url;
    }

    public String getId() {
        return this.id;
    }

    public static Builder builder(final String scope, final String url, final String id) {
        return new Builder(scope, url, id);
    }

    public static class Builder {
        private final String scope;
        private final String url;
        private final String id;

        public Builder(final String scope, final String url, final String id) {
            this.scope = scope;
            this.url = url;
            this.id = id;
        }

        public RemoteRepository build() {
            return new RemoteRepository(this.scope, this.url, this.id);
        }
    }
}