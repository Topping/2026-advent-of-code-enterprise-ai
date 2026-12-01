package com.enterprise.aoc.patterns;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * Textbook GoF Strategy contract encapsulating an interchangeable algorithmic family.
 */
@TextbookDesignPattern(
        value = DesignPatternType.STRATEGY,
        textbookCitation = "Gamma et al. (1994) — Strategy (p. 315)"
)
public interface EnterpriseStrategy<TInput, TOutput> {

    TOutput executeStrategy(TInput input);
}
