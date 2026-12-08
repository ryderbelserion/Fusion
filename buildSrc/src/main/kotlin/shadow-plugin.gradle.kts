plugins {
    id("com.gradleup.shadow")
    id("java-plugin")
}

tasks {
    shadowJar {
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE

        archiveClassifier.set("")

        exclude("META-INF/**")

        mergeServiceFiles()
    }

    build {
        dependsOn(shadowJar)
    }
}