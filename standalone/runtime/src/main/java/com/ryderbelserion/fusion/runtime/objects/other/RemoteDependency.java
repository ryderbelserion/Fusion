package com.ryderbelserion.fusion.runtime.objects.other;

import com.ryderbelserion.fusion.runtime.objects.other.artifact.DefaultArtifact;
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