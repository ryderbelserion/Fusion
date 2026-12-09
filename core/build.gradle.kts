plugins {
    `config-publish`
    `shadow-plugin`
}

project.group = "${rootProject.group}.core"

dependencies {
    api(project(":fusion-files"))
    api(project(":fusion-api"))
}

tasks {
    shadowJar {
        dependsOn(project(":fusion-files").tasks.shadowJar)
        dependsOn(project(":fusion-api").tasks.shadowJar)
    }
}