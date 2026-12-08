plugins {
    id("uk.gov.pipelines.kotlin-lib-config")
}

configure<JavaPluginExtension> {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

dependencies {
    testFixturesApi(libs.com.lemonappdev.konsist)

    listOf(
        libs.junit,
    ).forEach(::testImplementation)
}

// https://docs.konsist.lemonappdev.com/advanced/isolate-konsist-tests
tasks.withType<Test> {
    outputs.upToDateWhen { false }
}

mavenPublishingConfig {
    mavenConfigBlock {
        name.set(
            "GOV.UK Android Konsist conventions",
        )
        description.set(
            """
            Provides Konsist-related test fixtures for developer convenience.
            """.trimIndent(),
        )
    }
}
