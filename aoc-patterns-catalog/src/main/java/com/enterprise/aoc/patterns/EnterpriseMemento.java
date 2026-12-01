package com.enterprise.aoc.patterns;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.time.Instant;
import java.util.Objects;

/**
 * Textbook GoF Memento capturing an immutable point-in-time snapshot of domain state.
 */
@TextbookDesignPattern(
        value = DesignPatternType.MEMENTO,
        textbookCitation = "Gamma et al. (1994) — Memento (p. 283)"
)
public record EnterpriseMemento<TSnapshot>(
        TSnapshot capturedState,
        Instant capturedAt,
        String originatorName
) {
    public EnterpriseMemento {
        Objects.requireNonNull(capturedState, "capturedState must not be null");
        Objects.requireNonNull(capturedAt, "capturedAt must not be null");
        if (originatorName == null || originatorName.isBlank()) {
            throw new IllegalArgumentException("originatorName must not be blank");
        }
    }

    public static <TSnapshot> EnterpriseMemento<TSnapshot> capture(TSnapshot state, String originatorName) {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.MEMENTO,
                originatorName,
                "Captured immutable domain state memento snapshot"
        );
        return new EnterpriseMemento<>(state, Instant.now(), originatorName);
    }
}
