plugins {
    `config-publish`
}

project.group = "${rootProject.group}.hytale"

repositories {
    maven("https://maven.hytale.com/release")
}

dependencies {
    api(project(":fusion-kyori", configuration = "shadow"))

    api(libs.bundles.adventure) {
        exclude(group = "net.kyori", module = "adventure-text-serializer-legacy")
        exclude(group = "net.kyori", module = "adventure-text-logger-slf4j")
    }

    compileOnly(libs.hytale)
}