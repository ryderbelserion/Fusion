plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    api(project(":fusion-paper", configuration = "shadow"))

    compileOnly(libs.bundles.shared)
    compileOnly(libs.laser.paper)
}

tasks {
    runPaper.folia.registerTask()

    runServer {
        jvmArgs("-Dnet.kyori.ansi.colorLevel=truecolor")
        jvmArgs("-Dcom.mojang.eula.agree=true")

        defaultCharacterEncoding = Charsets.UTF_8.name()

        minecraftVersion(libs.versions.minecraft.get())
    }

    shadowJar {
        archiveFileName.set("fusion-bukkit.jarinjar")

        listOf(
            "org.spongepowered",
            "org.objectweb",
            "org.jspecify",
            "io.leangen",
            "org.yaml"
        ).forEach {
            relocate(it, "libs.$it")
        }
    }
}