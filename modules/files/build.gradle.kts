plugins {
    `config-publish`
}

project.group = "${rootProject.group}.files"

dependencies {
    api(libs.configurate.yaml)
    api(libs.jspecify)
}