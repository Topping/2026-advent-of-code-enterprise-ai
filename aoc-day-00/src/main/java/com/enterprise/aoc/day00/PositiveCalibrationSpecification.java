package com.enterprise.aoc.day00;

import com.enterprise.aoc.domain.ImmutableNumericTokenValueObject;
import com.enterprise.aoc.patterns.EnterpriseSpecification;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * DDD Specification enforcing that Day 00 calibration signals are strictly positive.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.SPECIFICATION,
        textbookCitation = "Evans & Fowler (1997) — Specification"
)
public class PositiveCalibrationSpecification implements EnterpriseSpecification<ImmutableNumericTokenValueObject> {

    @Override
    public boolean isSatisfiedBy(ImmutableNumericTokenValueObject candidate) {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.SPECIFICATION,
                "PositiveCalibrationSpecification",
                "Evaluating positivity specification for token " + candidate.rawValue()
        );
        return candidate.rawValue() > 0L;
    }
}
