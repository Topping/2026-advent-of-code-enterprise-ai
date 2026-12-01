package com.enterprise.aoc.infrastructure;

import com.enterprise.aoc.application.EnterpriseExecutiveReportPort;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.PuzzleExecutionOutcome;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Comparator;
import java.util.stream.Collectors;

/**
 * Hexagonal Secondary Adapter rendering governed outcomes into an Executive Boardroom Brief.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.HEXAGONAL_ADAPTER,
        textbookCitation = "Cockburn (2005) — Hexagonal Secondary Adapter"
)
public class ConsoleExecutiveSummaryReportAdapter implements EnterpriseExecutiveReportPort {

    @Override
    public String renderExecutiveReport(PuzzleExecutionOutcome outcome) {
        return switch (outcome) {
            case PuzzleExecutionOutcome.VerifiedPuzzleAnswer verified -> formatVerified(verified);
            case PuzzleExecutionOutcome.ComplianceAuditFailure failure -> formatComplianceFailure(failure);
            case PuzzleExecutionOutcome.GovernanceViolationOutcome violation -> formatGovernanceViolation(violation);
        };
    }

    private String formatVerified(PuzzleExecutionOutcome.VerifiedPuzzleAnswer verified) {
        String patternsList = verified.executedPatterns().stream()
                .map(DesignPatternType::name)
                .sorted(Comparator.naturalOrder())
                .collect(Collectors.joining(", "));

        String metricsBlock = verified.aiSynergyMetrics().entrySet().stream()
                .map(entry -> "  - " + entry.getKey() + ": " + entry.getValue())
                .collect(Collectors.joining("\n"));

        return """
                +==========================================================================+
                | 2026 ADVENT OF CODE ENTERPRISE AI — EXECUTIVE VALUE REALIZATION REPORT   |
                +==========================================================================+
                  Coordinate          : %s
                  Correlation ID      : %s
                  VERIFIED ANSWER     : %s
                  Execution Latency   : %d microseconds
                  Distinct Patterns   : %d executed on hot path
                  Audit Events Logged : %d
                  Executed Patterns   : %s
                  AI & Governance KPIs:
                %s
                +==========================================================================+
                """.formatted(
                verified.coordinate().formattedCode(),
                verified.correlationId(),
                verified.answer(),
                verified.durationMicros(),
                verified.executedPatterns().size(),
                verified.auditTrail().size(),
                patternsList,
                metricsBlock
        );
    }

    private String formatComplianceFailure(PuzzleExecutionOutcome.ComplianceAuditFailure failure) {
        return """
                +==========================================================================+
                | GOVERNANCE BLOCK: ANTI-YAGNI PATTERN QUOTA VIOLATION                     |
                +==========================================================================+
                  Coordinate         : %s
                  Correlation ID     : %s
                  Required Patterns  : %d
                  Executed Patterns  : %d (%s)
                  Remediation        : Inject more textbook GoF indirection before CAB merge.
                +==========================================================================+
                """.formatted(
                failure.coordinate().formattedCode(),
                failure.correlationId(),
                failure.requiredMinimumPatterns(),
                failure.actualExecutedPatterns(),
                failure.executedPatterns()
        );
    }

    private String formatGovernanceViolation(PuzzleExecutionOutcome.GovernanceViolationOutcome violation) {
        return """
                +==========================================================================+
                | GOVERNANCE VIOLATION DETECTED                                            |
                +==========================================================================+
                  Coordinate     : %s
                  Correlation ID : %s
                  Violation Code : %s
                  Remediation    : %s
                +==========================================================================+
                """.formatted(
                violation.coordinate().formattedCode(),
                violation.correlationId(),
                violation.violationCode(),
                violation.remediationMessage()
        );
    }
}
