package com.enterprise.aoc.day01;

import com.enterprise.aoc.domain.AbstractEnterpriseValueObject;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Objects;

/**
 * Immutable Value Object representing a validated positive North Pole container SKU identifier.
 * Enforces JEP 513 Flexible Constructor Bodies invariant validation prior to super().
 */
@TextbookDesignPattern(
        value = DesignPatternType.FLEXIBLE_CONSTRUCTOR_GUARD,
        textbookCitation = "OpenJDK JEP 513 — Flexible Constructor Bodies; Evans (2003) Value Object"
)
public final class Day01ContainerIdValueObject extends AbstractEnterpriseValueObject<Long>
        implements Comparable<Day01ContainerIdValueObject> {

    public Day01ContainerIdValueObject(Long containerId) {
        Objects.requireNonNull(containerId, "containerId must not be null");
        if (containerId <= 0L) {
            throw new IllegalArgumentException("Container ID must be strictly positive, got: " + containerId);
        }
        super(containerId);
    }

    public static Day01ContainerIdValueObject parse(String rawToken) {
        Objects.requireNonNull(rawToken, "rawToken must not be null");
        return new Day01ContainerIdValueObject(Long.parseLong(rawToken.trim()));
    }

    @Override
    public int compareTo(Day01ContainerIdValueObject other) {
        return Long.compare(rawValue(), other.rawValue());
    }
}
