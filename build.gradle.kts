/**
 * Generator task — wraps init.sh so the starter can be used via Gradle:
 *
 *   ./gradlew generate -PgroupId=com.example -PartifactId=myservice
 *   ./gradlew generate -PgroupId=com.example -PartifactId=myservice -Poutput=/path/to/output
 */
tasks.register("generate") {
    group = "generator"
    description = "Generate a new project from the template. Requires -PgroupId and -PartifactId."

    doLast {
        val groupId = project.findProperty("groupId") as String?
            ?: error("Missing property: -PgroupId=<your.group.id>")
        val artifactId = project.findProperty("artifactId") as String?
            ?: error("Missing property: -PartifactId=<your-artifact-id>")
        val output = project.findProperty("output") as String?

        val args = mutableListOf(
            "bash", "${rootProject.projectDir}/init.sh",
            "--groupId", groupId,
            "--artifactId", artifactId
        )
        output?.let { args += listOf("--output", it) }

        exec { commandLine(args) }
    }
}
