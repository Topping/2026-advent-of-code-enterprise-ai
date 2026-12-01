dependencies {
    api(project(":aoc-core-spi"))
    api(project(":aoc-patterns-catalog"))
    api(project(":aoc-core-domain"))
    implementation("io.quarkus:quarkus-arc")
}
