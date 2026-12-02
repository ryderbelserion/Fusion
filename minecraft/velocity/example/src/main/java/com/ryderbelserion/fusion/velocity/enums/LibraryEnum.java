package com.ryderbelserion.fusion.velocity.enums;

import com.ryderbelserion.fusion.runtime.objects.other.RemoteDependency;
import com.ryderbelserion.fusion.runtime.objects.other.artifact.DefaultArtifact;
import org.jspecify.annotations.NullMarked;

@NullMarked
public enum LibraryEnum {

    laser_paper(
            "com{}ryderbelserion{}laser",
            "laser-velocity",
            "1.7.0",
            "af1ffcce576740cc536df00b144dcc8a037a21155309ade336474c7a76f55d79",
            "laser-velocity.jar"
    );

    private final RemoteDependency dependency;

    LibraryEnum(final String groupId, final String artifactId, final String version, final String checksum, final String artifactName) {
        this.dependency = new RemoteDependency(new DefaultArtifact(
                artifactName,
                groupId,
                "%s/%s/%s/%s-%s.jar"
                        .formatted(
                                replaceEscapes(groupId).replace(".", "/"),
                                replaceEscapes(artifactId),
                                version,
                                replaceEscapes(artifactId),
                                version
                        ),
                checksum,
                version
        ));
    }

    public String replaceEscapes(final String value) {
        return value.replace("{}", ".");
    }

    public RemoteDependency getDependency() {
        return this.dependency;
    }

    public String getVersion() {
        return this.dependency.getVersion();
    }
}