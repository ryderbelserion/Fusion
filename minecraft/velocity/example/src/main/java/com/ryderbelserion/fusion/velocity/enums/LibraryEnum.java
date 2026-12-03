package com.ryderbelserion.fusion.velocity.enums;

import com.ryderbelserion.fusion.runtime.objects.other.RemoteDependency;
import com.ryderbelserion.fusion.runtime.objects.other.artifact.DefaultArtifact;
import com.ryderbelserion.fusion.velocity.Fusion;
import com.ryderbelserion.fusion.velocity.loader.LibraryLoader;
import org.jspecify.annotations.NullMarked;
import java.nio.file.Path;

@NullMarked
public enum LibraryEnum {

    laser_velocity(
            "com{}ryderbelserion{}laser",
            "laser-velocity",
            "1.7.0",
            "af1ffcce576740cc536df00b144dcc8a037a21155309ade336474c7a76f55d79",
            "laser-velocity.jar"
    ),
    laser_paper(
            "com{}ryderbelserion{}laser",
            "laser-paper",
            "1.7.0",
            "d07ef8b618b7b8eed46bea05c27013e85426c54a65635d9d488cc8a3b7159cfb",
            "laser-paper.jar"
    ),
    hikari(
            "com.zaxxer",
            "HikariCP",
            "7.1.0",
            "2be45c641b841e81df87292e181f2c203500c5f0e9a1676f135927387f3cf40b",
            "hikari-cp.jar"
    );

    private final Fusion fusion = Fusion.getFusion();

    private final LibraryLoader loader = this.fusion.getLoader();

    private final RemoteDependency dependency;
    private final Path path;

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
                version,
                this.path = this.loader.getFusionLibrary().getPath().resolve(artifactName)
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

    public Path getPath() {
        return this.path;
    }
}