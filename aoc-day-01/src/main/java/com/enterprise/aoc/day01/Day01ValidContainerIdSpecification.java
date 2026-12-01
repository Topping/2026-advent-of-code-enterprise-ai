package com.enterprise.aoc.day01;

import com.enterprise.aoc.patterns.EnterpriseSpecification;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * DDD Specification governing eligibility of Day 01 container SKU identifiers.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.SPECIFICATION,
        textbookCitation = "Evans & Fowler (1997) — Specification"
)
public class Day01ValidContainerIdSpecification
        implements EnterpriseSpecification<Day01ContainerIdValueObject> {

    @Override
    public boolean isSatisfiedBy(Day01ContainerIdValueObject candidate) {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.SPECIFICATION,
                "Day01ValidContainerIdSpecification",
                "Validating container SKU identifier " + candidate.rawValue()
        );
        return candidate.rawValue() > 0L;
    }
}
