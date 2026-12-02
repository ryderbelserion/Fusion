plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    api(project(":fusion-paper"))

    implementation(libs.laser.paper)

    compileOnly(libs.bundles.shared)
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
        listOf(
            "org.spongepowered",
            "org.jspecify",
            "io.leangen",
            "org.yaml"
        ).forEach {
            relocate(it, "libs.$it")
        }
    }
}