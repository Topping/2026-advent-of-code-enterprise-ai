package com.enterprise.aoc.day02;

import com.enterprise.aoc.patterns.EnterpriseAbstractFactory;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.PuzzleDayCoordinate;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.Objects;

/**
 * GoF Abstract Factory vending the appropriate Day 02 chromatic waypoint traversal strategy by puzzle part.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.ABSTRACT_FACTORY,
        textbookCitation = "Gamma et al. (1994) — Abstract Factory (p. 87)"
)
public class Day02TraversalStrategyAbstractFactory
        implements EnterpriseAbstractFactory<Day02WaypointTraversalStrategy, PuzzleDayCoordinate> {

    private final Day02ForwardCyclicDistanceStrategy forwardCyclicDistanceStrategy;

    protected Day02TraversalStrategyAbstractFactory() {
        this.forwardCyclicDistanceStrategy = null;
    }

    @Inject
    public Day02TraversalStrategyAbstractFactory(
            Day02ForwardCyclicDistanceStrategy forwardCyclicDistanceStrategy
    ) {
        this.forwardCyclicDistanceStrategy = Objects.requireNonNull(
                forwardCyclicDistanceStrategy,
                "forwardCyclicDistanceStrategy must not be null"
        );
    }

    @Override
    public Day02WaypointTraversalStrategy createProduct(PuzzleDayCoordinate coordinate) {
        Objects.requireNonNull(coordinate, "coordinate must not be null");
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.ABSTRACT_FACTORY,
                "Day02TraversalStrategyAbstractFactory",
                "Provisioned chromatic waypoint traversal strategy for " + coordinate.formattedCode()
        );
        return switch (coordinate.part()) {
            case 1 -> forwardCyclicDistanceStrategy;
            default -> throw new IllegalArgumentException("Unsupported Day 02 part: " + coordinate.part());
        };
    }
}
