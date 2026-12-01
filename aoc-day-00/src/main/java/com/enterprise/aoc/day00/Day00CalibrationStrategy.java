package com.enterprise.aoc.day00;

import com.enterprise.aoc.domain.ImmutablePuzzleAnswerValueObject;
import com.enterprise.aoc.patterns.EnterpriseStrategy;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * GoF Strategy interface for evaluating Day 00 calibration contexts.
 */
@TextbookDesignPattern(
        value = DesignPatternType.STRATEGY,
        textbookCitation = "Gamma et al. (1994) — Strategy (p. 315)"
)
public interface Day00CalibrationStrategy
        extends EnterpriseStrategy<Day00CalibrationContext, ImmutablePuzzleAnswerValueObject> {
}
