plugins {
    id("xyz.jpenilla.run-velocity")
    id("xyz.jpenilla.run-paper")

    `shadow-plugin`
}

rootProject.group = "com.ryderbelserion.fusion"
rootProject.version = "4.78.1"

tasks.register("publishLocally") {
    description = "Publishes the library to the local repository!"
    group = "fusion"

    notCompatibleWithConfigurationCache("The publish task is incompatible with the configuration cache.")

    dependsOn(subprojects.map { subproject -> subproject.tasks.matching { project -> project.name == "publishToMavenLocal" } })
}

tasks.register("publish") {
    description = "Publishes the library to the remote repository!"
    group = "fusion"

    notCompatibleWithConfigurationCache("The publish task is incompatible with the configuration cache.")

    dependsOn(subprojects.map { subproject -> subproject.tasks.matching { project -> project.name == "publish" } })
}

tasks {
    shadowJar {
        val plugins = subprojects.filter { subproject -> subproject.name.contains("example") }.map { project -> project.tasks.shadowJar }

        dependsOn(plugins)

        plugins.forEach { plugin ->
            from(zipTree(plugin.flatMap { project -> project.archiveFile })) { exclude("META-INF/MANIFEST.MF") }
        }
    }

    runPaper.folia.registerTask()

    runServer {
        jvmArgs("-Dnet.kyori.ansi.colorLevel=truecolor")
        jvmArgs("-Dcom.mojang.eula.agree=true")

        defaultCharacterEncoding = Charsets.UTF_8.name()

        minecraftVersion(libs.versions.minecraft.get())

        pluginJars.setFrom(rootProject.tasks.jar)

        runDirectory(rootDir.resolve("run").resolve("paper"))
    }

    runVelocity {
        velocityVersion(libs.versions.velocity.get())

        pluginJars.setFrom(rootProject.tasks.jar)

        runDirectory(rootDir.resolve("run").resolve("velocity"))
    }
}