package com.enterprise.aoc.domain;

import java.util.Objects;

/**
 * Strongly typed immutable Value Object representing a single line of Advent of Code input.
 */
public final class ImmutablePuzzleLineValueObject extends AbstractEnterpriseValueObject<String> {

    public ImmutablePuzzleLineValueObject(String rawValue) {
        Objects.requireNonNull(rawValue, "Puzzle line rawValue must not be null");
        super(rawValue);
    }

    public boolean isBlank() {
        return rawValue().isBlank();
    }

    public ImmutablePuzzleLineValueObject trimmed() {
        return new ImmutablePuzzleLineValueObject(rawValue().trim());
    }
}
