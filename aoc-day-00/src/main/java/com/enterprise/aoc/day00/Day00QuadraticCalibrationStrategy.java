package com.enterprise.aoc.day00;

import com.enterprise.aoc.domain.ImmutablePuzzleAnswerValueObject;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.Objects;

/**
 * GoF Strategy evaluating Part 2 via double-dispatch AST Visitor quadratic summation.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.STRATEGY,
        textbookCitation = "Gamma et al. (1994) — Strategy (p. 315)"
)
public class Day00QuadraticCalibrationStrategy implements Day00CalibrationStrategy {

    private final Day00CalibrationAstVisitor calibrationVisitor;

    @Inject
    public Day00QuadraticCalibrationStrategy(Day00CalibrationAstVisitor calibrationVisitor) {
        this.calibrationVisitor = Objects.requireNonNull(calibrationVisitor, "calibrationVisitor must not be null");
    }

    @Override
    public ImmutablePuzzleAnswerValueObject executeStrategy(Day00CalibrationContext context) {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.STRATEGY,
                "Day00QuadraticCalibrationStrategy",
                "Executing Part 2 quadratic calibration strategy"
        );
        long total = context.nodes().stream()
                .mapToLong(node -> node.accept(calibrationVisitor))
                .sum();
        return new ImmutablePuzzleAnswerValueObject(Long.toString(total));
    }
}
