plugins {
    `config-publish`
    `shadow-plugin`
}

project.group = "${rootProject.group}.runtime"
project.version = "1.0.0"

dependencies {
    api(libs.jspecify)
}