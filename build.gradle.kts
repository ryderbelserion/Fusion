plugins {
    `java-plugin`
}

rootProject.group = "com.ryderbelserion.fusion"
rootProject.version = "4.75.0"

tasks.register("publishLocally") {
    description = "Publishes the library to the local repository!"
    group = "fusion"

    dependsOn(subprojects.filter { !it.name.contains("example") }.map { it.tasks.matching { task -> task.name == "publishToMavenLocal" } })
}

tasks.register("publish") {
    description = "Publishes the library to the remote repository!"
    group = "fusion"

    dependsOn(subprojects.filter { !it.name.contains("example") }.map { it.tasks.matching { task -> task.name == "publish" } })
}