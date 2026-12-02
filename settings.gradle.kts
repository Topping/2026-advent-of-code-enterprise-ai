pluginManagement {
    val quarkusPluginId = providers.gradleProperty("quarkusPluginId").get()
    val quarkusPluginVersion = providers.gradleProperty("quarkusPluginVersion").get()
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
    plugins {
        id(quarkusPluginId) version quarkusPluginVersion
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "advent-of-code-2026-enterprise-ai"

include(
    ":aoc-core-spi",
    ":aoc-patterns-catalog",
    ":aoc-core-domain",
    ":aoc-core-application",
    ":aoc-core-infrastructure",
    ":aoc-day-00",
    ":aoc-day-01",
    ":aoc-day-02",
    ":aoc-runner",
    ":aoc-compliance-tests"
)
