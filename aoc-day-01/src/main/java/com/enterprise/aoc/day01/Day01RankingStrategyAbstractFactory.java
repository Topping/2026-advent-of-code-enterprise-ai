package com.enterprise.aoc.day01;

import com.enterprise.aoc.patterns.EnterpriseAbstractFactory;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.PuzzleDayCoordinate;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.Objects;

/**
 * GoF Abstract Factory vending the appropriate Day 01 frequency ranking strategy by puzzle part.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.ABSTRACT_FACTORY,
        textbookCitation = "Gamma et al. (1994) — Abstract Factory (p. 87)"
)
public class Day01RankingStrategyAbstractFactory
        implements EnterpriseAbstractFactory<Day01FrequencyRankingStrategy, PuzzleDayCoordinate> {

    private final Day01TopThreeMultiplicativeStrategy topThreeMultiplicativeStrategy;
    private final Day01BottomThreeMultiplicativeStrategy bottomThreeMultiplicativeStrategy;

    protected Day01RankingStrategyAbstractFactory() {
        this.topThreeMultiplicativeStrategy = null;
        this.bottomThreeMultiplicativeStrategy = null;
    }

    @Inject
    public Day01RankingStrategyAbstractFactory(
            Day01TopThreeMultiplicativeStrategy topThreeMultiplicativeStrategy,
            Day01BottomThreeMultiplicativeStrategy bottomThreeMultiplicativeStrategy
    ) {
        this.topThreeMultiplicativeStrategy = Objects.requireNonNull(
                topThreeMultiplicativeStrategy,
                "topThreeMultiplicativeStrategy must not be null"
        );
        this.bottomThreeMultiplicativeStrategy = Objects.requireNonNull(
                bottomThreeMultiplicativeStrategy,
                "bottomThreeMultiplicativeStrategy must not be null"
        );
    }

    @Override
    public Day01FrequencyRankingStrategy createProduct(PuzzleDayCoordinate coordinate) {
        Objects.requireNonNull(coordinate, "coordinate must not be null");
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.ABSTRACT_FACTORY,
                "Day01RankingStrategyAbstractFactory",
                "Provisioned frequency ranking strategy for " + coordinate.formattedCode()
        );
        return switch (coordinate.part()) {
            case 1 -> topThreeMultiplicativeStrategy;
            case 2 -> bottomThreeMultiplicativeStrategy;
            default -> throw new IllegalArgumentException("Unsupported Day 01 part: " + coordinate.part());
        };
    }
}
