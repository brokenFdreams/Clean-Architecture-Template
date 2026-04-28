plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}
rootProject.name = "{{ARTIFACT_ID}}"

include(":{{ARTIFACT_ID}}:domain")
include(":{{ARTIFACT_ID}}:usecase")
include(":{{ARTIFACT_ID}}:rest")
include(":{{ARTIFACT_ID}}:persistence-dynamodb")
include(":{{ARTIFACT_ID}}:application")

include(":common")
include(":common:types")
