plugins {
    `config-publish`
}

project.group = "${rootProject.group}.kyori"

repositories {
    maven("https://libraries.minecraft.net")
}

dependencies {
    api(project(":fusion-core"))

    compileOnly(libs.bundles.adventure)
    compileOnly(libs.brigadier)
}

tasks {
    shadowJar {
        dependsOn(project(":fusion-core").tasks.shadowJar)
    }
}