plugins {
    `config-publish`
    `shadow-plugin`
}

project.group = "${rootProject.group}.api"

dependencies {
    compileOnly(project(":fusion-files"))

    compileOnlyApi(libs.bundles.adventure)
}

tasks {
    shadowJar {
        dependsOn(project(":fusion-files").tasks.shadowJar)
    }
}