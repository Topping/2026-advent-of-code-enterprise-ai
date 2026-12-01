package com.enterprise.aoc.day01;

import com.enterprise.aoc.domain.AbstractEnterpriseValueObject;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Objects;

/**
 * Immutable Value Object encapsulating the Multiplicative Synergy Index for Day 01.
 * Enforces JEP 513 Flexible Constructor Bodies invariant validation prior to super().
 */
@TextbookDesignPattern(
        value = DesignPatternType.FLEXIBLE_CONSTRUCTOR_GUARD,
        textbookCitation = "OpenJDK JEP 513 — Flexible Constructor Bodies; Evans (2003) Value Object"
)
public final class Day01FrequencyProductValueObject extends AbstractEnterpriseValueObject<Long> {

    public Day01FrequencyProductValueObject(Long productValue) {
        Objects.requireNonNull(productValue, "productValue must not be null");
        if (productValue < 0L) {
            throw new IllegalArgumentException("Multiplicative synergy product must be non-negative, got: " + productValue);
        }
        super(productValue);
    }

    public String formattedAnswer() {
        return Long.toString(rawValue());
    }
}
