plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}.watcher"

dependencies {
    api(libs.configurate.yaml)
    api(libs.jspecify)
}

tasks {
    shadowJar {
        relocate("org.spongepowered", "${project.group}.internal.configurate")
    }
}