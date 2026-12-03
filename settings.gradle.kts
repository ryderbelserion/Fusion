pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "Fusion"

listOf(
    "minecraft/velocity/example" to "velocity-example",
    "minecraft/paper/example" to "paper-example",

    "minecraft/velocity" to "velocity",
    "minecraft/paper" to "paper",
    "minecraft/kyori" to "kyori",

    "standalone/addons/weeb-addon" to "weeb-addon-example",
    "standalone/addons" to "addons",

    "standalone/runtime" to "runtime",
    "standalone/files" to "files",
    "standalone/core" to "core",

    // annotation processor
    "modules/runtime/processor" to "processor",
    "modules/runtime/loader" to "loader",

    //"hytale" to "hytale",
    "api" to "api"
).forEach {
    includeProject(it.first, it.second)
}

fun includeProject(name: String) {
    includeProject(name) {
        this.name = "${rootProject.name.lowercase()}-$name"
    }
}

fun includeProject(folder: String, name: String) {
    includeProject(name) {
        this.name = "${rootProject.name.lowercase()}-$name"
        this.projectDir = file(folder)
    }
}

fun includeProject(name: String, block: ProjectDescriptor.() -> Unit) {
    include(name)
    project(":$name").apply(block)
}