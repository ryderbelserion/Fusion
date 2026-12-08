plugins {
    `config-publish`
}

project.group = "${rootProject.group}.files"

dependencies {
    api(libs.configurate.yaml)
    api(libs.jspecify)
}

tasks {
    shadowJar {
        relocate("org.spongepowered", "${project.group}.internal.configurate")
    }
}