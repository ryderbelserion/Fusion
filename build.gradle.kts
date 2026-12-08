plugins {
    `java-plugin`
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