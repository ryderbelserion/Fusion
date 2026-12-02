package com.ryderbelserion.fusion.runtime.objects.other;

import com.ryderbelserion.fusion.runtime.exceptions.DependencyException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.TimeUnit;

public class RemoteRepository {

    private final String scope;
    private final String url;
    private final String id;

    public RemoteRepository(final String scope, final String url, final String id) {
        this.scope = scope;
        this.url = url;
        this.id = id;
    }

    public InputStream open(final RemoteDependency dependency, final String userAgent) throws IOException {
        final URL target = URI.create(this.url + dependency.getArtifact().getArtifactUrl()).toURL();

        final URLConnection connection = target.openConnection();

        connection.setRequestProperty("User-Agent", userAgent);

        connection.setConnectTimeout((int) TimeUnit.SECONDS.toMillis(5));
        connection.setReadTimeout((int) TimeUnit.SECONDS.toMillis(10));

        return connection.getInputStream();
    }

    public byte[] download(final RemoteDependency dependency, final String userAgent) {
        try {
            try (final InputStream inputStream = open(dependency, userAgent)) {
                if (inputStream == null) {
                    throw new Exception("The repository isn't valid");
                }

                final byte[] bytes = inputStream.readAllBytes();

                if (bytes.length == 0) {
                    throw new DependencyException("The bytes are 0!");
                }

                return bytes;
            }
        } catch (final Exception exception) {
            throw new DependencyException("Failed to fetch dependency %s with user agent %s".formatted(dependency.getArtifact().getArtifactUrl(), userAgent));
        }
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