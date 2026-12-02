plugins {
    `config-publish`
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    api(project(":fusion-kyori"))

    compileOnly(libs.bundles.shared)
}

tasks {
    shadowJar {
        relocate("org.spongepowered.configurate", "${project.group}.internal.configurate")
        relocate("org.yaml.snakeyaml", "${project.group}.internal.snakeyaml")
    }
}