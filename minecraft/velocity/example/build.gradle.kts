plugins {
    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    api(project(":fusion-velocity", configuration = "shadow"))

    compileOnly(libs.laser.velocity)
}

tasks {
    runVelocity {
        version(libs.versions.velocity.get())
    }
}