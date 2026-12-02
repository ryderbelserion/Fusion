package com.ryderbelserion.fusion.runtime.objects.other.artifact;

import org.jspecify.annotations.NullMarked;

@NullMarked
public final class DefaultArtifact {

    private final String artifactName;
    private final String artifactUrl;
    private final String artifact;
    private final String checksum;
    private final String version;

    public DefaultArtifact(final String artifactName, final String artifact, final String artifactUrl, final String checksum, final String version) {
        this.artifactName = artifactName;
        this.artifactUrl = artifactUrl;
        this.artifact = artifact;
        this.checksum = checksum;
        this.version = version;
    }

    public String getArtifactName() {
        return this.artifactName;
    }

    public String getArtifactUrl() {
        return this.artifactUrl;
    }

    public String getArtifact() {
        return this.artifact;
    }

    public String getChecksum() {
        return this.checksum;
    }

    public String getVersion() {
        return this.version;
    }
}