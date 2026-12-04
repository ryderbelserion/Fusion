plugins {
    `config-publish`
    `shadow-plugin`
}

project.group = "${rootProject.group}.loader"
project.version = "1.0.0"

dependencies {
    api(libs.relocator) {
        isTransitive = false
    }
    api(libs.jspecify)
    api(libs.asm)
}

tasks {
    shadowJar {
        archiveClassifier.set("")
    }
}