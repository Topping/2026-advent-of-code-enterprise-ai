package com.enterprise.aoc.patterns;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.PatternExecutionAuditSession;
import com.enterprise.aoc.spi.PatternInvocationEvent;
import com.enterprise.aoc.spi.PuzzleExecutionOutcome;
import com.enterprise.aoc.spi.PuzzleExecutionRequest;
import com.enterprise.aoc.spi.PuzzleSolutionPort;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Textbook GoF Template Method skeleton orchestrating every daily puzzle's fixed execution phases.
 */
@TextbookDesignPattern(
        value = DesignPatternType.TEMPLATE_METHOD,
        textbookCitation = "Gamma et al. (1994) — Template Method (p. 325)"
)
public abstract class AbstractEnterpriseTemplateSolver<TIngested, TDomainContext>
        implements PuzzleSolutionPort {

    @Override
    public PuzzleExecutionOutcome execute(PuzzleExecutionRequest request) {
        return runTemplatePipeline(request);
    }

    protected PuzzleExecutionOutcome runTemplatePipeline(PuzzleExecutionRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        long startNanos = System.nanoTime();

        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.TEMPLATE_METHOD,
                getClass().getSimpleName(),
                "Initiating Template Method lifecycle for " + coordinate().formattedCode()
        );

        TIngested ingested = acquireAndSanitizeInput(request);
        TDomainContext domainContext = assembleDomainContext(ingested, request);
        String computedAnswer = evaluateBusinessLogic(domainContext, request);
        Map<String, String> metadata = buildInitialTelemetryMetadata(request);

        long durationMicros = Math.max(1L, (System.nanoTime() - startNanos) / 1_000L);
        return assembleVerifiedOutcome(request, computedAnswer, metadata, durationMicros);
    }

    protected abstract TIngested acquireAndSanitizeInput(PuzzleExecutionRequest request);

    protected abstract TDomainContext assembleDomainContext(TIngested ingested, PuzzleExecutionRequest request);

    protected abstract String evaluateBusinessLogic(TDomainContext domainContext, PuzzleExecutionRequest request);

    protected Map<String, String> buildInitialTelemetryMetadata(PuzzleExecutionRequest request) {
        return Map.of(
                "TemplateSolverClass", getClass().getSimpleName(),
                "Coordinate", coordinate().formattedCode()
        );
    }

    private PuzzleExecutionOutcome assembleVerifiedOutcome(
            PuzzleExecutionRequest request,
            String computedAnswer,
            Map<String, String> metadata,
            long durationMicros
    ) {
        Set<DesignPatternType> executedPatterns = Collections.emptySet();
        List<PatternInvocationEvent> auditTrail = List.of();

        if (EnterpriseTelemetryContext.CURRENT_SESSION.isBound()) {
            PatternExecutionAuditSession session = EnterpriseTelemetryContext.CURRENT_SESSION.get();
            executedPatterns = session.distinctPatternsExecuted();
            auditTrail = session.invocationTimeline();
        }

        return new PuzzleExecutionOutcome.VerifiedPuzzleAnswer(
                coordinate(),
                computedAnswer,
                request.correlationId(),
                executedPatterns,
                auditTrail,
                metadata,
                durationMicros
        );
    }
}
