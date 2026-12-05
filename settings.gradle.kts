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
    // example plugins
    // "minecraft/velocity/example" to "velocity-example",

    "minecraft/paper/example/template" to "paper-example-template",
    "minecraft/paper/example/loader" to "paper-example-loader",

    // platform modules
    "minecraft/velocity" to "velocity",
    "minecraft/paper" to "paper",

    // kyori module
    "minecraft/kyori" to "kyori",

    // addons example
    // "modules/runtime/addons/weeb-addon" to "weeb-addon-example",
    // addons processor
    "modules/runtime/addons" to "addons",
    // annotation processor
    "modules/runtime/processor" to "processor",
    // runtime processor
    "modules/runtime/loader" to "loader",

    // file processor
    "modules/files" to "files",

    // just because
    "minecraft" to "minecraft",
    "modules" to "modules",

    // hytale modules
    // "hytale" to "hytale",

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