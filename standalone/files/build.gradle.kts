plugins {
    `config-publish`
    `shadow-plugin`
}

project.group = "${rootProject.group}.files"

dependencies {
    api(libs.configurate.yaml)
    api(libs.jspecify)
}