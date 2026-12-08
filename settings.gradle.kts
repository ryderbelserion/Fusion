pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/")

        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "Fusion"

listOf(
    // example plugins
    "examples/velocity" to "velocity-example",
    "examples/paper" to "paper-example",
    "examples/fabric" to "fabric-example",

    // platform modules
    "minecraft/velocity" to "velocity",
    "minecraft/fabric" to "fabric",
    "minecraft/paper" to "paper",

    // kyori module
    "minecraft/kyori" to "kyori",

    // addons processor
    "modules/addons" to "addons",
    // file processor
    "modules/files" to "files",

    // hytale modules
    "hytale" to "hytale",

    // root modules
    "core" to "core",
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