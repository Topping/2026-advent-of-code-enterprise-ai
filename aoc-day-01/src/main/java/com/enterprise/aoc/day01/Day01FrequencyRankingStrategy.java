package com.enterprise.aoc.day01;

import com.enterprise.aoc.patterns.EnterpriseStrategy;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * GoF Strategy contract evaluating Day 01 container manifest frequency intelligence.
 */
@TextbookDesignPattern(
        value = DesignPatternType.STRATEGY,
        textbookCitation = "Gamma et al. (1994) — Strategy (p. 315)"
)
public interface Day01FrequencyRankingStrategy
        extends EnterpriseStrategy<Day01ManifestAnalysisContext, Day01FrequencyProductValueObject> {
}
