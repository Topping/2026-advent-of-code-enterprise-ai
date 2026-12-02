package com.enterprise.aoc.day02;

import com.enterprise.aoc.domain.AbstractEnterpriseValueObject;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Objects;

/**
 * Immutable Value Object wrapping the verified cumulative chromatic waypoint traversal distance.
 * Uses Java 25 Flexible Constructor Bodies (JEP 513) to reject negative distances prior to super().
 */
@TextbookDesignPattern(
        value = DesignPatternType.FLEXIBLE_CONSTRUCTOR_GUARD,
        textbookCitation = "OpenJDK JEP 513 — Flexible Constructor Bodies; Evans (2003) Value Object"
)
public final class Day02TraversalDistanceValueObject extends AbstractEnterpriseValueObject<Long> {

    public Day02TraversalDistanceValueObject(Long totalDistance) {
        Objects.requireNonNull(totalDistance, "totalDistance must not be null");
        if (totalDistance < 0L) {
            throw new IllegalArgumentException("Traversal distance must be non-negative, got: " + totalDistance);
        }
        super(totalDistance);
    }

    public String formattedAnswer() {
        return Long.toString(rawValue());
    }
}
