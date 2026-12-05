package com.ryderbelserion.fusion.paper.loader.objects.artifact;

import com.ryderbelserion.fusion.paper.loader.exceptions.DependencyException;
import me.lucko.jarrelocator.Relocation;
import org.jspecify.annotations.NullMarked;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;

@NullMarked
public final class DefaultArtifact {

    private final List<Relocation> relocations;
    private final String artifactName;
    private final String artifactUrl;
    private final String artifact;
    private final byte[] checksum;
    private final String version;

    public DefaultArtifact(final String artifactName, final String artifact, final String artifactUrl, final String checksum, final String version, final List<Relocation> relocations) {
        this.relocations = relocations;
        this.artifactName = artifactName;
        this.artifactUrl = artifactUrl;
        this.artifact = artifact;
        this.checksum = HexFormat.of().parseHex(checksum);
        this.version = version;
    }

    public List<Relocation> getRelocations() {
        return this.relocations;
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

    public byte[] getChecksum() {
        return this.checksum;
    }

    public boolean isValid(final byte[] hash) {
        return MessageDigest.isEqual(this.checksum, hash);
    }

    public MessageDigest createDigest() {
        try {
            return MessageDigest.getInstance("SHA-256");
        } catch (final NoSuchAlgorithmException exception) {
            throw new DependencyException("Failed to fetch SHA-256 algorithm for reason %s".formatted(exception.getMessage()));
        }
    }

    public String getVersion() {
        return this.version;
    }
}