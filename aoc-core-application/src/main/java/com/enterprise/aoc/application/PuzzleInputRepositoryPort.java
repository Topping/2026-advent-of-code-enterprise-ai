package com.enterprise.aoc.application;

import com.enterprise.aoc.domain.PuzzleInputAggregate;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.PuzzleDayCoordinate;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * Hexagonal Secondary Port for acquiring Advent of Code puzzle datasets.
 */
@TextbookDesignPattern(
        value = {DesignPatternType.HEXAGONAL_PORT, DesignPatternType.REPOSITORY},
        textbookCitation = "Cockburn (2005) — Hexagonal Port; Evans (2003) — Repository"
)
public interface PuzzleInputRepositoryPort {

    PuzzleInputAggregate loadInputAggregate(
            PuzzleDayCoordinate coordinate,
            String resourcePath,
            String correlationId
    );
}
