plugins {
    `config-publish`
    `shadow-plugin`
}

project.group = "${rootProject.group}.hytale"

repositories {
    maven("https://maven.hytale.com/release/")
}

dependencies {
    api(project(":fusion-core"))

    implementation(libs.bundles.adventure)

    compileOnly(libs.hytale)
}

tasks {
    shadowJar {
        dependsOn(project(":fusion-core").tasks.shadowJar)
    }
}