package com.enterprise.aoc.spi;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Sealed Algebraic Data Type (Java 21+/25) representing every governed execution outcome.
 */
@TextbookDesignPattern(
        value = DesignPatternType.SEALED_ADT_OUTCOME,
        textbookCitation = "Java Language Specification — Sealed Classes & Pattern Matching",
        antiYagniJustification = "Exhaustive type-safe governance outcomes prevent silent compliance bypass"
)
public sealed interface PuzzleExecutionOutcome
        permits PuzzleExecutionOutcome.VerifiedPuzzleAnswer,
                PuzzleExecutionOutcome.GovernanceViolationOutcome,
                PuzzleExecutionOutcome.ComplianceAuditFailure {

    PuzzleDayCoordinate coordinate();

    String correlationId();

    Set<DesignPatternType> executedPatterns();

    record VerifiedPuzzleAnswer(
            PuzzleDayCoordinate coordinate,
            String answer,
            String correlationId,
            Set<DesignPatternType> executedPatterns,
            List<PatternInvocationEvent> auditTrail,
            Map<String, String> aiSynergyMetrics,
            long durationMicros
    ) implements PuzzleExecutionOutcome {
        public VerifiedPuzzleAnswer {
            Objects.requireNonNull(coordinate, "coordinate must not be null");
            if (answer == null || answer.isBlank()) {
                throw new IllegalArgumentException("answer must not be blank");
            }
            Objects.requireNonNull(correlationId, "correlationId must not be null");
            executedPatterns = Set.copyOf(executedPatterns);
            auditTrail = List.copyOf(auditTrail);
            aiSynergyMetrics = Map.copyOf(aiSynergyMetrics);
        }

        public VerifiedPuzzleAnswer withAiSynergyMetrics(Map<String, String> enrichedMetrics) {
            return new VerifiedPuzzleAnswer(
                    coordinate,
                    answer,
                    correlationId,
                    executedPatterns,
                    auditTrail,
                    enrichedMetrics,
                    durationMicros
            );
        }
    }

    record GovernanceViolationOutcome(
            PuzzleDayCoordinate coordinate,
            String correlationId,
            String violationCode,
            String remediationMessage,
            Set<DesignPatternType> executedPatterns
    ) implements PuzzleExecutionOutcome {
        public GovernanceViolationOutcome {
            Objects.requireNonNull(coordinate, "coordinate must not be null");
            Objects.requireNonNull(correlationId, "correlationId must not be null");
            Objects.requireNonNull(violationCode, "violationCode must not be null");
            Objects.requireNonNull(remediationMessage, "remediationMessage must not be null");
            executedPatterns = Set.copyOf(executedPatterns);
        }
    }

    record ComplianceAuditFailure(
            PuzzleDayCoordinate coordinate,
            String correlationId,
            int requiredMinimumPatterns,
            int actualExecutedPatterns,
            Set<DesignPatternType> executedPatterns
    ) implements PuzzleExecutionOutcome {
        public ComplianceAuditFailure {
            Objects.requireNonNull(coordinate, "coordinate must not be null");
            Objects.requireNonNull(correlationId, "correlationId must not be null");
            executedPatterns = Set.copyOf(executedPatterns);
        }
    }
}
