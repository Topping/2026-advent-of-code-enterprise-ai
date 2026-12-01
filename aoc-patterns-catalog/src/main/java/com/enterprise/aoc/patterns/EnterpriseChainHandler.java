package com.enterprise.aoc.patterns;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * Textbook GoF Chain of Responsibility handler contract.
 */
@TextbookDesignPattern(
        value = DesignPatternType.CHAIN_OF_RESPONSIBILITY,
        textbookCitation = "Gamma et al. (1994) — Chain of Responsibility (p. 223)"
)
public interface EnterpriseChainHandler<TContext> {

    void linkNext(EnterpriseChainHandler<TContext> next);

    TContext handle(TContext context);
}
