plugins {
    `config-publish`
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    api(project(":fusion-kyori", configuration = "shadow"))

    compileOnly(libs.bundles.shared)
}