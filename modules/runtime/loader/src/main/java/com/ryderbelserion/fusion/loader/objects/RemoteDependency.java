package com.ryderbelserion.fusion.loader.objects;

import com.ryderbelserion.fusion.loader.objects.artifact.DefaultArtifact;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class RemoteDependency {

    private final DefaultArtifact artifact;

    public RemoteDependency(final DefaultArtifact artifact) {
        this.artifact = artifact;
    }

    public DefaultArtifact getArtifact() {
        return this.artifact;
    }

    public String getVersion() {
        return this.artifact.getVersion();
    }
}