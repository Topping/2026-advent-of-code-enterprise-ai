package com.enterprise.aoc.application;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.PuzzleSolutionPort;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * Hexagonal Port decoupling application orchestration from infrastructure Telemetry/AI Decorators.
 */
@TextbookDesignPattern(
        value = {DesignPatternType.HEXAGONAL_PORT, DesignPatternType.DECORATOR},
        textbookCitation = "Cockburn (2005); Gamma et al. (1994) — Decorator"
)
public interface PuzzleSolutionDecoratorPort {

    PuzzleSolutionPort decorate(PuzzleSolutionPort target);
}
