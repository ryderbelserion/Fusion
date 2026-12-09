plugins {
    `java-library`
}

project.version = rootProject.version

repositories {
    mavenCentral()

    maven("https://jitpack.io")

    maven("https://repo.codemc.io/repository/maven-public")

    maven("https://repo.opencollab.dev/maven-snapshots")

    maven("https://repo.crazycrew.us/releases")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

tasks {
    compileJava {
        options.encoding = Charsets.UTF_8.name()
        options.release.set(25)
    }

    javadoc {
        options.encoding = Charsets.UTF_8.name()
    }

    processResources {
        filteringCharset = Charsets.UTF_8.name()
    }

    jar {
        enabled = false
    }
}