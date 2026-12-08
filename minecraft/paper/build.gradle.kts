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
        dependsOn(project(":fusion-kyori").tasks.shadowJar)
    }
}