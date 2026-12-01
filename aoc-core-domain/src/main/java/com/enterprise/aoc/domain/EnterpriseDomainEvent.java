package com.enterprise.aoc.domain;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.PuzzleDayCoordinate;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Objects;

/**
 * Sealed hierarchy of Enterprise Domain Events dispatched over the Quarkus CDI Event Bus.
 */
@TextbookDesignPattern(
        value = {DesignPatternType.OBSERVER, DesignPatternType.SEALED_ADT_OUTCOME},
        textbookCitation = "Gamma et al. (1994) — Observer; Java Sealed Types"
)
public sealed interface EnterpriseDomainEvent
        permits EnterpriseDomainEvent.PuzzleIngestionCompletedEvent,
                EnterpriseDomainEvent.PuzzleComputationCompletedEvent,
                EnterpriseDomainEvent.AiSynergyAuditCompletedEvent {

    PuzzleDayCoordinate coordinate();

    String correlationId();

    record PuzzleIngestionCompletedEvent(
            PuzzleDayCoordinate coordinate,
            int lineCount,
            String correlationId
    ) implements EnterpriseDomainEvent {
        public PuzzleIngestionCompletedEvent {
            Objects.requireNonNull(coordinate, "coordinate must not be null");
            Objects.requireNonNull(correlationId, "correlationId must not be null");
        }
    }

    record PuzzleComputationCompletedEvent(
            PuzzleDayCoordinate coordinate,
            String answer,
            int distinctPatternsUsed,
            String correlationId
    ) implements EnterpriseDomainEvent {
        public PuzzleComputationCompletedEvent {
            Objects.requireNonNull(coordinate, "coordinate must not be null");
            Objects.requireNonNull(answer, "answer must not be null");
            Objects.requireNonNull(correlationId, "correlationId must not be null");
        }
    }

    record AiSynergyAuditCompletedEvent(
            PuzzleDayCoordinate coordinate,
            String synergyRating,
            String correlationId
    ) implements EnterpriseDomainEvent {
        public AiSynergyAuditCompletedEvent {
            Objects.requireNonNull(coordinate, "coordinate must not be null");
            Objects.requireNonNull(synergyRating, "synergyRating must not be null");
            Objects.requireNonNull(correlationId, "correlationId must not be null");
        }
    }
}
