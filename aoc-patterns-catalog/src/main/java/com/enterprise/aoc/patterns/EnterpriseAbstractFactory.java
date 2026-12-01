package com.enterprise.aoc.patterns;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * Textbook GoF Abstract Factory contract for creating families of enterprise puzzle strategies.
 */
@TextbookDesignPattern(
        value = DesignPatternType.ABSTRACT_FACTORY,
        textbookCitation = "Gamma et al. (1994) — Abstract Factory (p. 87)"
)
public interface EnterpriseAbstractFactory<TProduct, TConfig> {

    TProduct createProduct(TConfig configuration);
}
