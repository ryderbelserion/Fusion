plugins {
    alias(libs.plugins.fabric.loom)

    `shadow-plugin`
}

project.group = "${rootProject.group}.fabric"

repositories {
    maven("https://maven.fabricmc.net/")
}

dependencies {
    compileOnly(libs.fabric.loader)
    compileOnly(libs.fabric.api)

    minecraft(libs.minecraft)

    api(project(":fusion-core"))
    implementation(libs.kyori.fabric)
}

tasks {
    /*shadowJar {
        configurations.set(emptyList())
    }*/
}