package com.enterprise.aoc.day01;

import com.enterprise.aoc.patterns.EnterpriseFlyweightCache;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * GoF Flyweight Cache interning recurring Day01ContainerIdValueObject instances
 * across the container manifest to eliminate duplicate immutable allocations.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.FLYWEIGHT,
        textbookCitation = "Gamma et al. (1994) — Flyweight (p. 195)"
)
public class Day01ContainerIdFlyweightCache
        extends EnterpriseFlyweightCache<String, Day01ContainerIdValueObject> {

    public Day01ContainerIdValueObject resolveContainerId(String lexicalLine) {
        return acquire(lexicalLine.trim(), Day01ContainerIdValueObject::parse);
    }
}
