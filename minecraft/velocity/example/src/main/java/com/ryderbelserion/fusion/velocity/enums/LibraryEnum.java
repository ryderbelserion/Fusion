package com.ryderbelserion.fusion.velocity.enums;

import com.ryderbelserion.fusion.runtime.objects.other.RemoteDependency;
import com.ryderbelserion.fusion.runtime.objects.other.artifact.DefaultArtifact;
import org.jspecify.annotations.NullMarked;

@NullMarked
public enum LibraryEnum {

    laser_paper(
            "com{}ryderbelserion{}laser",
            "laser-paper",
            "1.7.0",
            "d07ef8b618b7b8eed46bea05c27013e85426c54a65635d9d488cc8a3b7159cfb",
            "laser-paper.jar"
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