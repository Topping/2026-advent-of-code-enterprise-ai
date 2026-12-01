package com.enterprise.aoc.patterns;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * Textbook GoF Decorator marker interface exposing the wrapped delegate component.
 */
@TextbookDesignPattern(
        value = DesignPatternType.DECORATOR,
        textbookCitation = "Gamma et al. (1994) — Decorator (p. 175)"
)
public interface EnterpriseDecorator<TDelegate> {

    TDelegate delegate();
}
