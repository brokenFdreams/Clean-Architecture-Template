project.base.archivesName.set("{{ARTIFACT_ID}}-application")

plugins {
    id(Plugins.QUARKUS) version PluginsVersions.QUARKUS
    id(Plugins.KOTLIN) version PluginsVersions.KOTLIN
}

dependencies {
    // BOM
    implementation(enforcedPlatform(Libs.QUARKUS_BOM))

    // project
    implementation(project(":{{ARTIFACT_ID}}:domain"))
    implementation(project(":{{ARTIFACT_ID}}:usecase"))
    implementation(project(":{{ARTIFACT_ID}}:rest"))
    implementation(project(":{{ARTIFACT_ID}}:persistence-dynamodb"))
    implementation(project(":common:types"))
    // kotlin
    implementation(Libs.KOTLIN_JDK8)
    implementation(Libs.KOTLIN_REFLECT)
    implementation(Libs.ARROW)
    // quarkus
    implementation(Libs.QUARKUS_RESTEASY_JACKSON)
    implementation(Libs.QUARKUS_SMALLRYE_OPENAPI)
    implementation(Libs.QUARKUS_KOTLIN)
    // AWS
    implementation(Libs.QUARKUS_AMAZON_LAMBDA_HTTP)
    implementation(Libs.QUARKUS_AMAZON_DYNAMODB)
    implementation(Libs.TESTCONTAINERS_JUNIT)
    // jackson
    implementation(Libs.JACKSON_KOTLIN)

    // test
    testImplementation(testFixtures(project(":{{ARTIFACT_ID}}:domain")))
    testImplementation(testFixtures(project(":{{ARTIFACT_ID}}:usecase")))
    testImplementation(testFixtures(project(":{{ARTIFACT_ID}}:rest")))
//    testImplementation(testFixtures(project(":{{ARTIFACT_ID}}:persistence-in-memory")))
    testImplementation(testFixtures(project(":{{ARTIFACT_ID}}:persistence-dynamodb")))
    testImplementation(testFixtures(project(":common:types")))
    testImplementation(Libs.QUARKUS_TEST)
    testImplementation(Libs.KOTEST_JUNIT)
    testImplementation(Libs.KOTEST_ARROW)
    testImplementation(Libs.JUNIT_ENGINE)
    testImplementation(Libs.JUNIT_PARAMS)

    testFixturesImplementation(testFixtures(project(":{{ARTIFACT_ID}}:domain")))
    testFixturesImplementation(testFixtures(project(":{{ARTIFACT_ID}}:usecase")))
    testFixturesImplementation(testFixtures(project(":{{ARTIFACT_ID}}:rest")))
//    testFixturesImplementation(testFixtures(project(":{{ARTIFACT_ID}}:persistence-in-memory")))
    testFixturesImplementation(testFixtures(project(":{{ARTIFACT_ID}}:persistence-dynamodb")))
    testFixturesImplementation(testFixtures(project(":common:types")))
    testFixturesImplementation(Libs.ARROW)
}

tasks.build {
    dependsOn("quarkusBuild")
}
