plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    api(project(":fusion-paper"))

    implementation(libs.laser.paper)

    compileOnly(libs.bundles.shared)
}

tasks {
    shadowJar {
        dependsOn(project(":fusion-paper").tasks.shadowJar)

        listOf(
            "org.spongepowered",
            "org.jspecify",
            "io.leangen"
        ).forEach {
            relocate(it, "libs.$it")
        }
    }
}