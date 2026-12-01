package com.enterprise.aoc.spi;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable telemetry record emitted every time a textbook design pattern executes on the hot path.
 */
public record PatternInvocationEvent(
        Instant timestamp,
        DesignPatternType pattern,
        String componentName,
        String detail,
        String threadName
) {
    public PatternInvocationEvent {
        Objects.requireNonNull(timestamp, "timestamp must not be null");
        Objects.requireNonNull(pattern, "pattern must not be null");
        Objects.requireNonNull(componentName, "componentName must not be null");
        Objects.requireNonNull(detail, "detail must not be null");
        Objects.requireNonNull(threadName, "threadName must not be null");
    }
}
