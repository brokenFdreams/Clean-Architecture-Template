object LibsVersions {
    const val QUARKUS = "3.35.0"
    const val QUARKUS_DYNAMODB = "3.17.0"
    const val ARROW = "2.2.2.1"
    const val JACKSON = "2.21.2"
    const val JAKARTA = "4.0.0"
    const val JAKARTA_VALIDATION = "3.1.1"
    const val SLF4J = "2.0.13"
    const val KOTEST = "6.1.11"
    const val KOTEST_ARROW = "2.0.0"
    const val JUNIT = "6.0.3"
    const val TESTCONTAINERS = "1.21.4"
}

object Libs {

    // Kotlin
    const val KOTLIN_STDLIB = "org.jetbrains.kotlin:kotlin-stdlib:${Global.KOTLIN_VERSION}"
    const val KOTLIN_JDK8 = "org.jetbrains.kotlin:kotlin-stdlib-jdk8:${Global.KOTLIN_VERSION}"
    const val KOTLIN_REFLECT = "org.jetbrains.kotlin:kotlin-reflect:${Global.KOTLIN_VERSION}"
    const val ARROW = "io.arrow-kt:arrow-core:${LibsVersions.ARROW}"

    // Jackson
    const val JACKSON_KOTLIN = "com.fasterxml.jackson.module:jackson-module-kotlin:${LibsVersions.JACKSON}"
    const val JACKSON_DATABIND = "com.fasterxml.jackson.core:jackson-databind:${LibsVersions.JACKSON}"
    const val JACKSON_JSR = "com.fasterxml.jackson.datatype:jackson-datatype-jsr310:${LibsVersions.JACKSON}"

    // Quarkus BOM
    const val QUARKUS_BOM = "io.quarkus:quarkus-bom:${LibsVersions.QUARKUS}"

    // Quarkus Extensions
    const val QUARKUS_RESTEASY_JACKSON = "io.quarkus:quarkus-resteasy-jackson"
    const val QUARKUS_SMALLRYE_OPENAPI = "io.quarkus:quarkus-smallrye-openapi"
    const val QUARKUS_KOTLIN = "io.quarkus:quarkus-kotlin"
    const val QUARKUS_TEST = "io.quarkus:quarkus-junit5"
    const val QUARKUS_AMAZON_LAMBDA_HTTP = "io.quarkus:quarkus-amazon-lambda-http"
    const val QUARKUS_AMAZON_DYNAMODB =
        "io.quarkiverse.amazonservices:quarkus-amazon-dynamodb-enhanced:${LibsVersions.QUARKUS_DYNAMODB}"
    const val QUARKUS_HIBERNATE_VALIDATOR = "io.quarkus:quarkus-hibernate-validator"
    const val JAKARTA = "jakarta.ws.rs:jakarta.ws.rs-api:${LibsVersions.JAKARTA}"
    const val JAKARTA_VALIDATION = "jakarta.validation:jakarta.validation-api:${LibsVersions.JAKARTA_VALIDATION}"

    // Database

    // Logging
    const val SLF4J_API = "org.slf4j:slf4j-api:${LibsVersions.SLF4J}"

    //Test
    const val JUNIT_PARAMS = "org.junit.jupiter:junit-jupiter-params:${LibsVersions.JUNIT}"
    const val JUNIT = "org.junit.jupiter:junit-jupiter:${LibsVersions.JUNIT}"
    const val JUNIT_ENGINE = "org.junit.jupiter:junit-jupiter-engine:${LibsVersions.JUNIT}"
    const val KOTEST_JUNIT = "io.kotest:kotest-runner-junit5:${LibsVersions.KOTEST}"
    const val KOTEST_ARROW = "io.kotest.extensions:kotest-assertions-arrow-jvm:${LibsVersions.KOTEST_ARROW}"
    const val TESTCONTAINERS_JUNIT = "org.testcontainers:junit-jupiter:${LibsVersions.TESTCONTAINERS}"
}
