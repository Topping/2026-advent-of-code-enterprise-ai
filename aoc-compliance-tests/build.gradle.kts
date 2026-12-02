val archunitVersion = providers.gradleProperty("archunitVersion").get()

dependencies {
    testImplementation(project(":aoc-core-spi"))
    testImplementation(project(":aoc-patterns-catalog"))
    testImplementation(project(":aoc-core-domain"))
    testImplementation(project(":aoc-core-application"))
    testImplementation(project(":aoc-core-infrastructure"))
    testImplementation(project(":aoc-day-00"))
    testImplementation(project(":aoc-day-01"))
    testImplementation(project(":aoc-day-02"))
    testImplementation(project(":aoc-runner"))

    testImplementation("com.tngtech.archunit:archunit-junit5:$archunitVersion")
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
