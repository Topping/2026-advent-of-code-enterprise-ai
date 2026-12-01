package com.enterprise.aoc.domain;

/**
 * Strongly typed immutable Value Object encapsulating a computed Advent of Code puzzle answer.
 */
public final class ImmutablePuzzleAnswerValueObject extends AbstractEnterpriseValueObject<String> {

    public ImmutablePuzzleAnswerValueObject(String rawValue) {
        if (rawValue == null || rawValue.isBlank()) {
            throw new IllegalArgumentException("Puzzle answer rawValue must not be blank");
        }
        super(rawValue);
    }
}
