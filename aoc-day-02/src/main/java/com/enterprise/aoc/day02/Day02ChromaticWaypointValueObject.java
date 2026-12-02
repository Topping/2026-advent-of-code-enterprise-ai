package com.enterprise.aoc.day02;

import com.enterprise.aoc.domain.AbstractEnterpriseValueObject;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Objects;

/**
 * Immutable Value Object representing a single chromatic waypoint on the 6-spectrum rail (r, o, y, g, b, v).
 * Enforces JEP 513 Flexible Constructor Bodies invariant validation prior to super().
 */
@TextbookDesignPattern(
        value = DesignPatternType.FLEXIBLE_CONSTRUCTOR_GUARD,
        textbookCitation = "OpenJDK JEP 513 — Flexible Constructor Bodies; Evans (2003) Value Object"
)
public final class Day02ChromaticWaypointValueObject extends AbstractEnterpriseValueObject<Character> {

    public static final String CANONICAL_SPECTRUM = "roygbv";
    public static final int SPECTRUM_CYCLE_LENGTH = CANONICAL_SPECTRUM.length();

    private final int spectralIndex;

    public Day02ChromaticWaypointValueObject(Character chromaticSymbol) {
        Objects.requireNonNull(chromaticSymbol, "chromaticSymbol must not be null");
        char normalized = Character.toLowerCase(chromaticSymbol);
        int index = CANONICAL_SPECTRUM.indexOf(normalized);
        if (index < 0) {
            throw new IllegalArgumentException(
                    "Unsupported chromatic waypoint symbol: '" + chromaticSymbol
                            + "'. Expected one of: " + CANONICAL_SPECTRUM
            );
        }
        super(normalized);
        this.spectralIndex = index;
    }

    public static Day02ChromaticWaypointValueObject originRedWaypoint() {
        return new Day02ChromaticWaypointValueObject('r');
    }

    public int spectralIndex() {
        return spectralIndex;
    }
}
