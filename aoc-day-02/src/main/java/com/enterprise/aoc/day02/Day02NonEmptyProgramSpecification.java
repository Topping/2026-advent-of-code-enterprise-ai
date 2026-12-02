package com.enterprise.aoc.day02;

import com.enterprise.aoc.patterns.EnterpriseSpecification;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * DDD Specification enforcing that a Day 02 chromatic waypoint program contains
 * at least one executable instruction before traversal strategy execution.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.SPECIFICATION,
        textbookCitation = "Evans (2003) — Specification Pattern"
)
public class Day02NonEmptyProgramSpecification
        implements EnterpriseSpecification<Day02WaypointProgramContext> {

    @Override
    public boolean isSatisfiedBy(Day02WaypointProgramContext candidate) {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.SPECIFICATION,
                "Day02NonEmptyProgramSpecification",
                "Verified Day 02 chromatic waypoint program contains >= 1 executable instruction"
        );
        return candidate != null && !candidate.instructionNodes().isEmpty();
    }
}
