plugins {
    `config-publish`
    `shadow-plugin`
}

project.group = "${rootProject.group}.runtime"
project.version = "1.0.0"

dependencies {
    api(libs.jspecify)
    api(libs.asm)
}

tasks {
    shadowJar {
        archiveClassifier.set("")

        relocate("org.objectweb.asm", "${rootProject.group}.libs.asm")
    }
}