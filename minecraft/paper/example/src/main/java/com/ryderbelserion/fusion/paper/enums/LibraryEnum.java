package com.ryderbelserion.fusion.paper.enums;

import com.ryderbelserion.fusion.paper.Fusion;
import com.ryderbelserion.fusion.paper.loader.LibraryManager;
import com.ryderbelserion.fusion.paper.loader.objects.RemoteDependency;
import com.ryderbelserion.fusion.paper.loader.objects.artifact.DefaultArtifact;
import com.ryderbelserion.fusion.paper.loader.utils.ParseUtils;
import me.lucko.jarrelocator.Relocation;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NullMarked;
import java.nio.file.Path;
import java.util.List;

@NullMarked
public enum LibraryEnum {

    laser_velocity(
            "com{}ryderbelserion{}laser",
            "laser-velocity",
            "1.7.0",
            "af1ffcce576740cc536df00b144dcc8a037a21155309ade336474c7a76f55d79",
            "laser-velocity.jar",
            "laser-velocity-remapped",
            ParseUtils.of("com{}ryderbelserion{}fusion{}libs{}laser", "com.ryderbelserion.laser")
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
            "hikari-cp.jar",
            "hikari-cp-remapped.jar",
            ParseUtils.of("com{}ryderbelserion{}fusion{}libs{}hikari", "com.zaxxer.hikari")
    );

    private final Fusion fusion = JavaPlugin.getPlugin(Fusion.class);

    private final LibraryManager loader = this.fusion.getLibraryManager();

    private final Path source = this.loader.getParent();

    private final List<Relocation> relocations;
    private final RemoteDependency dependency;
    private final Path remappedPath;
    private final Path path;

    LibraryEnum(final String groupId,
                final String artifactId,
                final String version,
                final String checksum,
                final String artifactName,
                final String remappedName,
                final Relocation... relocations
                ) {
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
                this.remappedPath = this.source.resolve(remappedName),
                this.path = this.source.resolve(artifactName),
                this.relocations = List.of(relocations)
        ));
    }

    LibraryEnum(
            final String groupId,
            final String artifactId,
            final String version,
            final String checksum,
            final String artifactName,
            final Relocation... relocations
    ) {
        this(groupId, artifactId, version, checksum, artifactName, artifactName, relocations);
    }

    public String replaceEscapes(final String value) {
        return value.replace("{}", ".");
    }

    public List<Relocation> getRelocations() {
        return this.relocations;
    }

    public RemoteDependency getDependency() {
        return this.dependency;
    }

    public String getVersion() {
        return this.dependency.getVersion();
    }

    public Path getRemappedPath() {
        return this.remappedPath;
    }

    public Path getPath() {
        return this.path;
    }
}