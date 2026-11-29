plugins {
    id("com.gradleup.shadow")
    id("java-plugin")
}

tasks {
    shadowJar {
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE

        mergeServiceFiles()

        archiveClassifier.set("")

        exclude("META-INF/**")
    }
}