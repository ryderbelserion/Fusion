plugins {
    id("xyz.jpenilla.run-velocity")
    id("xyz.jpenilla.run-paper")

    `shadow-plugin`
}

rootProject.group = "com.ryderbelserion.fusion"
rootProject.version = "4.76.0"

tasks.register("publishLocally") {
    description = "Publishes the library to the local repository!"
    group = "fusion"

    dependsOn(subprojects.map { task -> task.tasks.matching { task -> task.name == "publishToMavenLocal" } })
}

tasks.register("publish") {
    description = "Publishes the library to the remote repository!"
    group = "fusion"

    dependsOn(subprojects.map { task -> task.tasks.matching { task -> task.name == "publish" } })
}

tasks {
    shadowJar {
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE

        subprojects {
            dependsOn(project.tasks.build)
        }

        val files = subprojects.filter { it.name.contains("example") }.mapNotNull {
            val file = it.tasks.shadowJar.get().archiveFile

            if (file.isPresent) {
                zipTree(file.get().asFile)
            } else {
                null
            }
        }

        from(files) {
            exclude("META-INF/MANIFEST.MF")
        }

        doFirst {
            files.forEach { file ->
                file.matching { include("META-INF/MANIFEST.MF") }.files.forEach {
                    manifest.from(it)
                }
            }
        }
    }

    runPaper.folia.registerTask()

    runServer {
        jvmArgs("-Dnet.kyori.ansi.colorLevel=truecolor")
        jvmArgs("-Dcom.mojang.eula.agree=true")

        defaultCharacterEncoding = Charsets.UTF_8.name()

        minecraftVersion(libs.versions.minecraft.get())

        pluginJars.setFrom(rootProject.tasks.shadowJar)

        runDirectory(rootDir.resolve("run").resolve("paper"))
    }

    runVelocity {
        velocityVersion(libs.versions.velocity.get())

        pluginJars.setFrom(rootProject.tasks.shadowJar)

        runDirectory(rootDir.resolve("run").resolve("velocity"))
    }
}