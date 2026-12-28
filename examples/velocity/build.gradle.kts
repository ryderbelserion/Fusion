plugins {
    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    api(project(":fusion-velocity"))

    implementation(libs.laser.velocity)
}

tasks {
    shadowJar {
        dependsOn(project(":fusion-velocity").tasks.shadowJar)

        listOf(
            "org.spongepowered",
            "org.jspecify",
            "io.leangen"
        ).forEach {
            relocate(it, "libs.$it")
        }
    }
}