package com.enterprise.aoc.spi;

import java.util.Objects;

/**
 * Immutable request contract initiating an audited enterprise puzzle execution.
 */
public record PuzzleExecutionRequest(
        PuzzleDayCoordinate coordinate,
        String inputResourcePath,
        String correlationId,
        boolean strictComplianceMode,
        int minimumPatternQuota
) {
    public PuzzleExecutionRequest {
        Objects.requireNonNull(coordinate, "coordinate must not be null");
        if (inputResourcePath == null || inputResourcePath.isBlank()) {
            throw new IllegalArgumentException("inputResourcePath must not be blank");
        }
        if (correlationId == null || correlationId.isBlank()) {
            throw new IllegalArgumentException("correlationId must not be blank");
        }
        if (minimumPatternQuota < 1) {
            throw new IllegalArgumentException("minimumPatternQuota must be at least 1");
        }
    }
}
