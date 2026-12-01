package com.enterprise.aoc.spi;

/**
 * Strongly typed coordinate identifying an Advent of Code year, day, and part.
 */
public record PuzzleDayCoordinate(int year, int day, int part) {

    public PuzzleDayCoordinate {
        if (year < 2026) {
            throw new IllegalArgumentException("Enterprise governance mandates year >= 2026, got: " + year);
        }
        if (day < 0 || day > 25) {
            throw new IllegalArgumentException("Advent of Code day must be in [0, 25], got: " + day);
        }
        if (part != 1 && part != 2) {
            throw new IllegalArgumentException("Advent of Code part must be 1 or 2, got: " + part);
        }
    }

    public String formattedCode() {
        return String.format("AOC-%d-D%02d-P%d", year, day, part);
    }
}
