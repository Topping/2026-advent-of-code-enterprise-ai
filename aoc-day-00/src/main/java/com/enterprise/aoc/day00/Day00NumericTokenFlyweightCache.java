package com.enterprise.aoc.day00;

import com.enterprise.aoc.domain.ImmutableNumericTokenValueObject;
import com.enterprise.aoc.patterns.EnterpriseFlyweightCache;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * GoF Flyweight Cache deduplicating parsed ImmutableNumericTokenValueObject instances.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.FLYWEIGHT,
        textbookCitation = "Gamma et al. (1994) — Flyweight (p. 195)"
)
public class Day00NumericTokenFlyweightCache extends EnterpriseFlyweightCache<String, ImmutableNumericTokenValueObject> {

    public ImmutableNumericTokenValueObject resolveToken(String lexicalLine) {
        return acquire(lexicalLine.trim(), ImmutableNumericTokenValueObject::parse);
    }
}
