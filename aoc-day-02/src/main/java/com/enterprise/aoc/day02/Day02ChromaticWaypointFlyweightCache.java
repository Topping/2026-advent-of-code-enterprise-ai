package com.enterprise.aoc.day02;

import com.enterprise.aoc.patterns.EnterpriseFlyweightCache;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * GoF Flyweight Cache interning the 6 canonical chromatic waypoint value objects (r, o, y, g, b, v)
 * across arbitrarily long agritech robot programs.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.FLYWEIGHT,
        textbookCitation = "Gamma et al. (1994) — Flyweight (p. 195)"
)
public class Day02ChromaticWaypointFlyweightCache
        extends EnterpriseFlyweightCache<Character, Day02ChromaticWaypointValueObject> {

    public Day02ChromaticWaypointValueObject resolveWaypoint(char symbol) {
        char normalized = Character.toLowerCase(symbol);
        return acquire(normalized, Day02ChromaticWaypointValueObject::new);
    }
}
