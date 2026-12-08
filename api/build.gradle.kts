plugins {
    `config-publish`
}

project.group = "${rootProject.group}.api"

dependencies {
    compileOnly(project(":fusion-files", configuration = "shadow"))

    compileOnly(libs.kyori.api)
    compileOnly(libs.kyori.text)
}