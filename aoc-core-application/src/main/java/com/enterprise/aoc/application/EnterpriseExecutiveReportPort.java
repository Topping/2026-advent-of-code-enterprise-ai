package com.enterprise.aoc.application;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.PuzzleExecutionOutcome;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * Hexagonal Secondary Port rendering governed execution outcomes for C-suite consumption.
 */
@TextbookDesignPattern(
        value = DesignPatternType.HEXAGONAL_PORT,
        textbookCitation = "Cockburn (2005) — Hexagonal Secondary Port"
)
public interface EnterpriseExecutiveReportPort {

    String renderExecutiveReport(PuzzleExecutionOutcome outcome);
}
