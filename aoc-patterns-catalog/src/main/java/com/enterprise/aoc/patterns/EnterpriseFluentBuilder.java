package com.enterprise.aoc.patterns;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * Textbook GoF Builder contract enforcing step-wise immutable context assembly.
 */
@TextbookDesignPattern(
        value = DesignPatternType.BUILDER,
        textbookCitation = "Gamma et al. (1994) — Builder (p. 97)"
)
public interface EnterpriseFluentBuilder<TResult> {

    TResult build();
}
