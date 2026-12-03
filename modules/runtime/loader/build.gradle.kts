plugins {
    `config-publish`
    `java-plugin`
}

project.group = "${rootProject.group}.loader"
project.version = "1.0.0"

dependencies {
    api(libs.jspecify)
}