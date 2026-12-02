package com.ryderbelserion.fusion.loader.enums;

import com.ryderbelserion.fusion.runtime.objects.other.RemoteDependency;
import com.ryderbelserion.fusion.runtime.objects.other.artifact.DefaultArtifact;
import org.jspecify.annotations.NonNull;

public enum LibraryEnum {

    tinylog_impl("tinylog-impl", "2.8.1", "org.tinylog", "tinylog-impl"),
    tinylog_api("tinylog-api", "2.8.1", "org.tinylog", "tinylog-api");

    private final RemoteDependency dependency;

    LibraryEnum(final String artifact, final String version, final String group, final String id) {
        this.dependency = new RemoteDependency(new DefaultArtifact("%s:%s:%s".formatted(group, artifact, version)));
    }

    public @NonNull final RemoteDependency getDependency() {
        return this.dependency;
    }
}