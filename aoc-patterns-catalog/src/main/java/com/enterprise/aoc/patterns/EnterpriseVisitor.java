package com.enterprise.aoc.patterns;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * Textbook GoF Visitor contract executing type-safe operations over an element hierarchy.
 */
@TextbookDesignPattern(
        value = DesignPatternType.VISITOR,
        textbookCitation = "Gamma et al. (1994) — Visitor (p. 331)"
)
@FunctionalInterface
public interface EnterpriseVisitor<TElement, TResult> {

    TResult visit(TElement element);
}
