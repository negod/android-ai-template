import io.gitlab.arturbosch.detekt.extensions.DetektExtension

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.android.lint) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.ktlint) apply false
    alias(libs.plugins.kover)
}

subprojects {
    pluginManager.withPlugin("io.gitlab.arturbosch.detekt") {
        extensions.configure<DetektExtension> {
            buildUponDefaultConfig = true
            config.setFrom(rootProject.files("config/detekt/detekt.yml"))
        }
    }
}

dependencies {
    kover(project(":app"))
    kover(project(":core:domain"))
    kover(project(":core:data"))
    kover(project(":core:designsystem"))
    kover(project(":feature:home"))
}

tasks.register("testAll") {
    group = "verification"
    description = "Runs every local JVM and Robolectric test."
    dependsOn(
        ":app:testDebugUnitTest",
        ":core:data:test",
        ":core:designsystem:testDebugUnitTest",
        ":core:domain:test",
        ":feature:home:testDebugUnitTest",
    )
}

tasks.register("staticAnalysis") {
    group = "verification"
    description = "Runs Android Lint, detekt, and ktlint."
    dependsOn(
        ":app:lintDebug",
        ":core:data:detekt",
        ":core:data:ktlintCheck",
        ":core:designsystem:lintDebug",
        ":core:designsystem:detekt",
        ":core:designsystem:ktlintCheck",
        ":core:domain:detekt",
        ":core:domain:ktlintCheck",
        ":feature:home:lintDebug",
        ":feature:home:detekt",
        ":feature:home:ktlintCheck",
        ":app:detekt",
        ":app:ktlintCheck",
    )
}

tasks.register("verify") {
    group = "verification"
    description = "Runs the local CI checks and creates a debug APK."
    dependsOn("testAll", "staticAnalysis", "koverVerify", ":app:assembleDebug")
}
