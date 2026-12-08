plugins {
    `config-publish`
    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    api(project(":fusion-kyori"))
}

tasks {
    shadowJar {
        dependsOn(project(":fusion-kyori").tasks.shadowJar)
    }
}