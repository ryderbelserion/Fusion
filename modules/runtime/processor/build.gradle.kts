plugins {
    `config-publish`
    `java-plugin`
}

project.group = "${rootProject.group}.loader.processor"
project.version = "1.0.0"

java {
    sourceSets.named("main").get().resources {
        srcDir("src/ap/resources")
    }

    sourceSets.named("main").get().java {
        srcDir("src/ap/java")
    }
}

dependencies {
    api(libs.gson)
}