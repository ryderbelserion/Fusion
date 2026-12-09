plugins {
    `config-publish`
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    api(project(":fusion-core"))

    compileOnly(libs.bundles.shared)
}

tasks {
    shadowJar {
        dependsOn(project(":fusion-core").tasks.shadowJar)
    }
}