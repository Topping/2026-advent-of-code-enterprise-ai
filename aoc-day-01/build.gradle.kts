dependencies {
    implementation(project(":aoc-core-spi"))
    implementation(project(":aoc-patterns-catalog"))
    implementation(project(":aoc-core-domain"))
    implementation(project(":aoc-core-application"))
    implementation(project(":aoc-core-infrastructure"))
    implementation("io.quarkus:quarkus-arc")

    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
