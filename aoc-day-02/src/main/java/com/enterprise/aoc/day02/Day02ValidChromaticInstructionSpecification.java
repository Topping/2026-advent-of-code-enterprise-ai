package com.enterprise.aoc.day02;

import com.enterprise.aoc.patterns.EnterpriseSpecification;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * DDD Specification governing whether a chromatic waypoint token belongs to the canonical 6-color rail.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.SPECIFICATION,
        textbookCitation = "Evans (2003) — Specification Pattern"
)
public class Day02ValidChromaticInstructionSpecification
        implements EnterpriseSpecification<Day02ChromaticWaypointValueObject> {

    @Override
    public boolean isSatisfiedBy(Day02ChromaticWaypointValueObject candidate) {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.SPECIFICATION,
                "Day02ValidChromaticInstructionSpecification",
                "Validated chromatic waypoint token against 6-spectrum rail"
        );
        return candidate != null
                && candidate.spectralIndex() >= 0
                && candidate.spectralIndex() < Day02ChromaticWaypointValueObject.SPECTRUM_CYCLE_LENGTH;
    }
}
