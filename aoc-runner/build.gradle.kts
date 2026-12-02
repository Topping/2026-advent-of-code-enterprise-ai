plugins {
    id("io.quarkus")
}

dependencies {
    implementation(project(":aoc-core-spi"))
    implementation(project(":aoc-patterns-catalog"))
    implementation(project(":aoc-core-domain"))
    implementation(project(":aoc-core-application"))
    implementation(project(":aoc-core-infrastructure"))
    implementation(project(":aoc-day-00"))
    implementation(project(":aoc-day-01"))
    implementation(project(":aoc-day-02"))

    implementation("io.quarkus:quarkus-picocli")
    implementation("io.quarkus:quarkus-arc")

    testImplementation("io.quarkus:quarkus-junit5")
    testImplementation("org.junit.jupiter:junit-jupiter")
}
