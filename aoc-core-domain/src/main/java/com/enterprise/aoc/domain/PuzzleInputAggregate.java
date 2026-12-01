package com.enterprise.aoc.domain;

import java.util.List;
import java.util.Objects;
import java.util.SequencedCollection;
import java.util.stream.Stream;

/**
 * Aggregate root encapsulating an immutable SequencedCollection of puzzle input lines.
 */
public final class PuzzleInputAggregate {

    private final List<ImmutablePuzzleLineValueObject> lines;

    public PuzzleInputAggregate(SequencedCollection<ImmutablePuzzleLineValueObject> lines) {
        Objects.requireNonNull(lines, "lines must not be null");
        this.lines = List.copyOf(lines);
    }

    public List<ImmutablePuzzleLineValueObject> lines() {
        return lines;
    }

    public Stream<ImmutablePuzzleLineValueObject> stream() {
        return lines.stream();
    }

    public int lineCount() {
        return lines.size();
    }

    public boolean isEmpty() {
        return lines.isEmpty();
    }
}
