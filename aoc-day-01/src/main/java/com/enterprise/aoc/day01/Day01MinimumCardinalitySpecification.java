package com.enterprise.aoc.day01;

import com.enterprise.aoc.patterns.EnterpriseSpecification;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Objects;

/**
 * DDD Specification enforcing that a Day 01 manifest analysis context contains
 * at least three distinct container SKU identifiers prior to Top-3 ranking.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.SPECIFICATION,
        textbookCitation = "Evans & Fowler (1997) — Specification"
)
public class Day01MinimumCardinalitySpecification
        implements EnterpriseSpecification<Day01ManifestAnalysisContext> {

    private static final int MINIMUM_DISTINCT_CONTAINERS = 3;

    @Override
    public boolean isSatisfiedBy(Day01ManifestAnalysisContext candidate) {
        Objects.requireNonNull(candidate, "candidate must not be null");
        int distinctCount = candidate.frequencyNodes().size();
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.SPECIFICATION,
                "Day01MinimumCardinalitySpecification",
                "Verified minimum cardinality invariant (" + distinctCount + " >= " + MINIMUM_DISTINCT_CONTAINERS + ")"
        );
        return distinctCount >= MINIMUM_DISTINCT_CONTAINERS;
    }
}
