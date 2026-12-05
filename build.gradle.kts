plugins {
    `java-plugin`
}

rootProject.group = "com.ryderbelserion.fusion"
rootProject.version = "4.74.0"

tasks.register("publishLocally") {
    description = "Publishes the library to the local repository!"
    group = "fusion"

    dependsOn(subprojects.filter { !it.name.contains("example") && !it.name.contains("minecraft") && !it.name.contains("modules") }.map { it.tasks.matching { it.name == "publishToMavenLocal" } })
}

tasks.register("publish") {
    description = "Publishes the library to the remote repository!"
    group = "fusion"

    dependsOn(subprojects.filter { !it.name.contains("example") && !it.name.contains("minecraft") && !it.name.contains("modules") }.map { it.tasks.matching { it.name == "publish" } })
}