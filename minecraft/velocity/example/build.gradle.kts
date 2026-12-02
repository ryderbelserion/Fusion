plugins {
    `config-publish`
    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    //api(project(":fusion-runtime"))
}

tasks {
    runVelocity {
        version(libs.versions.velocity.get())
    }
}