import java.time.LocalDate

plugins {
    id("com.jeff-media.fix-javadoc-plugin")
    id("shadow-plugin")

    `maven-publish`
}

val libs: VersionCatalog = extensions.getByType(VersionCatalogsExtension::class.java).named("libs")

java {
    withSourcesJar()
    withJavadocJar()
}

tasks {
    javadoc {
        val name = rootProject.name
        val options = options as StandardJavadocDocletOptions

        options.encoding = Charsets.UTF_8.name()
        options.overview("src/main/javadoc/overview.html")
        options.use()
        options.isDocFilesSubDirs = true
        options.windowTitle("$name ${rootProject.version} API Documentation")
        options.docTitle("<h1>$name ${rootProject.version} API</h1>")
        options.bottom("Copyright © ${LocalDate.now().year} Ryder Belserion")
        options.linkSource(true)
        options.addBooleanOption("html5", true)
    }

    publishing {
        publications {
            create<MavenPublication>("maven") {
                groupId = rootProject.group as String
                artifactId = project.name

                artifact(tasks.named("sourcesJar"))
                artifact(tasks.named("javadocJar"))

                from(components["shadow"])
            }
        }

        repositories {
            maven {
                url = uri(libs.findVersion("url").get().toString())

                credentials {
                    username = System.getenv().getOrDefault("GRADLE_USERNAME", "")
                    password = System.getenv().getOrDefault("GRADLE_PASSWORD", "")
                }
            }
        }
    }

    withType<com.jeff_media.fixjavadoc.FixJavadoc> {
        configureEach {
            newLineOnMethodParameters.set(false)
            keepOriginal.set(false)
        }
    }
}