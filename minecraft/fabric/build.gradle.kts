plugins {
    alias(libs.plugins.fabric.loom)

    `config-publish`
    `shadow-plugin`
}

project.group = "${rootProject.group}.fabric"

repositories {
    maven("https://maven.fabricmc.net/")
}

dependencies {
    api(project(":fusion-kyori"))

    implementation("net.kyori:adventure-platform-fabric:7.2.0")

    minecraft(libs.minecraft)

    compileOnly(libs.fabric.loader)
    compileOnly(libs.fabric.api)
}