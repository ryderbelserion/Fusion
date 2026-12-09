import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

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
        val plugins = subprojects.filter { it.name.contains("example") }.map { task -> task.tasks.named<ShadowJar>("shadowJar") }

        dependsOn(plugins)

        plugins.forEach { jar ->
            from(zipTree(jar.flatMap { it.archiveFile })) { exclude("META-INF/MANIFEST.MF") }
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