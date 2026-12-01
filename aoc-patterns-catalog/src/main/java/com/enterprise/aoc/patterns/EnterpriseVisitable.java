package com.enterprise.aoc.patterns;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * Textbook GoF Visitable element contract supporting double-dispatch traversal.
 */
@TextbookDesignPattern(
        value = DesignPatternType.VISITOR,
        textbookCitation = "Gamma et al. (1994) — Visitor (p. 331)"
)
public interface EnterpriseVisitable<TSelf extends EnterpriseVisitable<TSelf>> {

    @SuppressWarnings("unchecked")
    default <TResult> TResult accept(EnterpriseVisitor<TSelf, TResult> visitor) {
        return visitor.visit((TSelf) this);
    }
}
