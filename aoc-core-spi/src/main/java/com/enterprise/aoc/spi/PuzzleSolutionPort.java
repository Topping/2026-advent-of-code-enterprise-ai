package com.enterprise.aoc.spi;

/**
 * Hexagonal Primary Port implemented by every Advent of Code daily solution vertical slice.
 */
@TextbookDesignPattern(
        value = DesignPatternType.HEXAGONAL_PORT,
        textbookCitation = "Alistair Cockburn (2005) — Hexagonal Architecture",
        antiYagniJustification = "Decouples festive puzzle math from future enterprise multi-channel transports"
)
public interface PuzzleSolutionPort {

    PuzzleDayCoordinate coordinate();

    PuzzleExecutionOutcome execute(PuzzleExecutionRequest request);
}
