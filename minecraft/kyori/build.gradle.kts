plugins {
    `config-publish`
}

project.group = "${rootProject.group}.kyori"

repositories {
    maven("https://libraries.minecraft.net")
}

dependencies {
    api(project(":fusion-core", configuration = "shadow"))

    compileOnly(libs.bundles.adventure)
    compileOnly(libs.brigadier)
}