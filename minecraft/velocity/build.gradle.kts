plugins {
    `config-publish`
    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    api(project(":fusion-core"))
}

tasks {
    shadowJar {
        dependsOn(project(":fusion-core").tasks.shadowJar)
    }
}