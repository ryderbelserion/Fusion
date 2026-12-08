plugins {
    alias(libs.plugins.fabric.loom)

    `shadow-plugin`
}

project.group = "${rootProject.group}.fabric"

configurations {
    resolvable("shade") {
        extendsFrom(shadow)
    }
}

repositories {
    maven("https://maven.fabricmc.net/")
}

dependencies {
    api(project(":fusion-fabric"))

    compileOnly(libs.fabric.loader)
    compileOnly(libs.fabric.api)

    minecraft(libs.minecraft)
}

tasks {
    shadowJar {
        dependsOn(project(":fusion-fabric").tasks.shadowJar)

        configurations.set(emptyList())
    }

    processResources {
        filteringCharset = Charsets.UTF_8.name()

        duplicatesStrategy = DuplicatesStrategy.INCLUDE

        inputs.properties(
            // global
            "artifact" to rootProject.name,
            "group" to project.group,
            "version" to rootProject.version,
            "description" to rootProject.description.toString(),

            // fabric
            "id" to rootProject.name.lowercase(),
            "fabricloader" to libs.versions.fabric.loader.get(),

            // generic
            "minecraft" to libs.versions.minecraft.get(),

            // website
            "website" to "https://github.com/${rootProject.property("repository_owner")}/${rootProject.name}",
        )

        with(copySpec {
            include("*paper-plugin.yml", "*fabric.mod.json", "*version.json")

            from("src/main/resources") {
                expand(inputs.properties)
            }
        })
    }
}