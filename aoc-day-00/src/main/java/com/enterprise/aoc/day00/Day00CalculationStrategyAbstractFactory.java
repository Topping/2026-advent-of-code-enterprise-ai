package com.enterprise.aoc.day00;

import com.enterprise.aoc.patterns.EnterpriseAbstractFactory;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.PuzzleDayCoordinate;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.Objects;

/**
 * GoF Abstract Factory vending the appropriate Day 00 strategy for Part 1 or Part 2.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.ABSTRACT_FACTORY,
        textbookCitation = "Gamma et al. (1994) — Abstract Factory (p. 87)"
)
public class Day00CalculationStrategyAbstractFactory
        implements EnterpriseAbstractFactory<Day00CalibrationStrategy, PuzzleDayCoordinate> {

    private final Day00AdditiveCalibrationStrategy additiveStrategy;
    private final Day00QuadraticCalibrationStrategy quadraticStrategy;

    @Inject
    public Day00CalculationStrategyAbstractFactory(
            Day00AdditiveCalibrationStrategy additiveStrategy,
            Day00QuadraticCalibrationStrategy quadraticStrategy
    ) {
        this.additiveStrategy = Objects.requireNonNull(additiveStrategy, "additiveStrategy must not be null");
        this.quadraticStrategy = Objects.requireNonNull(quadraticStrategy, "quadraticStrategy must not be null");
    }

    @Override
    public Day00CalibrationStrategy createProduct(PuzzleDayCoordinate coordinate) {
        Objects.requireNonNull(coordinate, "coordinate must not be null");
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.ABSTRACT_FACTORY,
                "Day00CalculationStrategyAbstractFactory",
                "Provisioned strategy product for " + coordinate.formattedCode()
        );
        return switch (coordinate.part()) {
            case 1 -> additiveStrategy;
            case 2 -> quadraticStrategy;
            default -> throw new IllegalArgumentException("Unsupported Day 00 part: " + coordinate.part());
        };
    }
}
