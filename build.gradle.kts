import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.api.tasks.testing.Test
import org.gradle.api.tasks.testing.logging.TestExceptionFormat
import org.gradle.jvm.toolchain.JavaLanguageVersion

allprojects {
    group = "com.enterprise.aoc"
    version = "2026.1.0-ENTERPRISE-SNAPSHOT"

    repositories {
        mavenCentral()
    }
}

val quarkusPlatformGroupId = providers.gradleProperty("quarkusPlatformGroupId").get()
val quarkusPlatformArtifactId = providers.gradleProperty("quarkusPlatformArtifactId").get()
val quarkusPlatformVersion = providers.gradleProperty("quarkusPlatformVersion").get()

subprojects {
    if (name == "aoc-runner") {
        apply(plugin = "java")
    } else {
        apply(plugin = "java-library")
    }

    extensions.configure<JavaPluginExtension> {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(25))
        }
    }

    dependencies {
        "implementation"(enforcedPlatform("$quarkusPlatformGroupId:$quarkusPlatformArtifactId:$quarkusPlatformVersion"))
    }

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        if ("-parameters" !in options.compilerArgs) {
            options.compilerArgs.add("-parameters")
        }
    }

    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
        systemProperty("java.util.logging.manager", "org.jboss.logmanager.LogManager")
        testLogging {
            exceptionFormat = TestExceptionFormat.FULL
            showCauses = true
            showStackTraces = true
        }
    }
}

tasks.register("enterpriseGovernanceAudit") {
    group = "verification"
    description = "Executes all enterprise unit tests, Quarkus integration checks, and Anti-YAGNI ArchUnit fitness functions."
    dependsOn(subprojects.map { "${it.path}:check" })
    doLast {
        println("==========================================================================")
        println(" 2026 ADVENT OF CODE ENTERPRISE AI — GOVERNANCE AUDIT CERTIFIED: PLATINUM")
        println(" Anti-YAGNI Compliance: VERIFIED | Java 25 LTS: VERIFIED | Quarkus 4: OK")
        println("==========================================================================")
    }
}
