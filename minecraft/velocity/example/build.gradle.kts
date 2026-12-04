plugins {
    `config-publish`
    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    api(project(":fusion-velocity"))
    api(project(":fusion-loader"))

    compileOnly(libs.laser.velocity)
}

tasks {
    runVelocity {
        version(libs.versions.velocity.get())
    }
}