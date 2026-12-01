package com.enterprise.aoc.patterns;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * Textbook GoF Command contract encapsulating an actionable enterprise request.
 */
@TextbookDesignPattern(
        value = DesignPatternType.COMMAND,
        textbookCitation = "Gamma et al. (1994) — Command (p. 233)"
)
@FunctionalInterface
public interface EnterpriseCommand<TResult> {

    TResult execute();
}
