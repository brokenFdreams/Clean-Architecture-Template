project.base.archivesName.set("{{ARTIFACT_ID}}-usecase")

dependencies {
    // project
    implementation(project(":{{ARTIFACT_ID}}:domain"))
    implementation(project(":common:types"))
    // kotlin
    implementation(Libs.KOTLIN_JDK8)
    implementation(Libs.KOTLIN_REFLECT)
    implementation(Libs.ARROW)

    // test
    testImplementation(Libs.KOTEST_JUNIT)
    testImplementation(Libs.KOTEST_ARROW)
    testImplementation(Libs.JUNIT_ENGINE)
    testImplementation(Libs.JUNIT_PARAMS)
    testImplementation(testFixtures(project(":{{ARTIFACT_ID}}:domain")))
    testImplementation(testFixtures(project(":common:types")))

    testFixturesImplementation(Libs.ARROW)
    testFixturesImplementation(testFixtures(project(":{{ARTIFACT_ID}}:domain")))
    testFixturesImplementation(testFixtures(project(":common:types")))
}