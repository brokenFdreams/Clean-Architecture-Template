project.base.archivesName.set("{{ARTIFACT_ID}}-rest")

plugins {
    id(Plugins.KOTLIN) version PluginsVersions.KOTLIN
}

dependencies {
    // project
    implementation(project(":{{ARTIFACT_ID}}:domain"))
    implementation(project(":{{ARTIFACT_ID}}:usecase"))
    implementation(project(":common:types"))
    // kotlin
    implementation(Libs.KOTLIN_JDK8)
    implementation(Libs.KOTLIN_REFLECT)
    implementation(Libs.ARROW)
    // jackson
    implementation(Libs.JACKSON_KOTLIN)
    // jakarta APIs for JAX-RS annotations
    compileOnly(Libs.JAKARTA)
    compileOnly(Libs.JAKARTA_VALIDATION)

    // test
    testImplementation(testFixtures(project(":{{ARTIFACT_ID}}:domain")))
    testImplementation(testFixtures(project(":{{ARTIFACT_ID}}:usecase")))
    testImplementation(testFixtures(project(":common:types")))
    testImplementation(Libs.KOTEST_JUNIT)
    testImplementation(Libs.KOTEST_ARROW)
    testImplementation(Libs.JUNIT_ENGINE)
    testImplementation(Libs.JUNIT_PARAMS)

    testFixturesImplementation(testFixtures(project(":{{ARTIFACT_ID}}:domain")))
    testFixturesImplementation(testFixtures(project(":{{ARTIFACT_ID}}:usecase")))
    testFixturesImplementation(testFixtures(project(":common:types")))
    testFixturesImplementation(Libs.ARROW)
}
