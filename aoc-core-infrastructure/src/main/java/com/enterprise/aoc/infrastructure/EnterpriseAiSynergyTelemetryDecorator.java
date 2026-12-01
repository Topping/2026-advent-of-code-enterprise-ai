package com.enterprise.aoc.infrastructure;

import com.enterprise.aoc.domain.EnterpriseDomainEvent;
import com.enterprise.aoc.patterns.EnterpriseDecorator;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.PuzzleDayCoordinate;
import com.enterprise.aoc.spi.PuzzleExecutionOutcome;
import com.enterprise.aoc.spi.PuzzleExecutionRequest;
import com.enterprise.aoc.spi.PuzzleSolutionPort;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.event.Event;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * GoF Decorator & Proxy enriching deterministic Advent of Code answers with mandatory
 * C-suite AI Synergy Telemetry and North Pole OKR metadata.
 */
@TextbookDesignPattern(
        value = {DesignPatternType.DECORATOR, DesignPatternType.PROXY},
        textbookCitation = "Gamma et al. (1994) — Decorator (p. 175) & Proxy (p. 207)"
)
public final class EnterpriseAiSynergyTelemetryDecorator
        implements PuzzleSolutionPort, EnterpriseDecorator<PuzzleSolutionPort> {

    private final PuzzleSolutionPort delegate;
    private final Event<EnterpriseDomainEvent> domainEventBus;

    public EnterpriseAiSynergyTelemetryDecorator(
            PuzzleSolutionPort delegate,
            Event<EnterpriseDomainEvent> domainEventBus
    ) {
        this.delegate = Objects.requireNonNull(delegate, "delegate must not be null");
        this.domainEventBus = Objects.requireNonNull(domainEventBus, "domainEventBus must not be null");
    }

    @Override
    public PuzzleSolutionPort delegate() {
        return delegate;
    }

    @Override
    public PuzzleDayCoordinate coordinate() {
        return delegate.coordinate();
    }

    @Override
    public PuzzleExecutionOutcome execute(PuzzleExecutionRequest request) {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.DECORATOR,
                "EnterpriseAiSynergyTelemetryDecorator",
                "Decorating solution port with AI Synergy Telemetry"
        );
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.PROXY,
                "EnterpriseAiSynergyTelemetryDecorator",
                "Proxied controlled invocation to " + delegate.coordinate().formattedCode()
        );

        PuzzleExecutionOutcome outcome = delegate.execute(request);
        if (outcome instanceof PuzzleExecutionOutcome.VerifiedPuzzleAnswer verified) {
            Map<String, String> enrichedMetrics = new LinkedHashMap<>(verified.aiSynergyMetrics());
            enrichedMetrics.put("Enterprise AI Synergy Index", "99.97% (Board Approved)");
            enrichedMetrics.put("Subatomic Native Readiness", "PLATINUM");
            enrichedMetrics.put("YAGNI Violation Score", "EXEMPLARY");
            enrichedMetrics.put("North Pole Q4 OKR Alignment", "SYNERGIZED");
            enrichedMetrics.put("Execution Substrate", detectExecutionSubstrate());

            domainEventBus.fire(new EnterpriseDomainEvent.AiSynergyAuditCompletedEvent(
                    verified.coordinate(),
                    "PLATINUM-99.97%",
                    request.correlationId()
            ));

            var snapshotPatterns = EnterpriseTelemetryContext.CURRENT_SESSION.isBound()
                    ? EnterpriseTelemetryContext.CURRENT_SESSION.get().distinctPatternsExecuted()
                    : verified.executedPatterns();
            var snapshotTrail = EnterpriseTelemetryContext.CURRENT_SESSION.isBound()
                    ? EnterpriseTelemetryContext.CURRENT_SESSION.get().invocationTimeline()
                    : verified.auditTrail();

            return new PuzzleExecutionOutcome.VerifiedPuzzleAnswer(
                    verified.coordinate(),
                    verified.answer(),
                    verified.correlationId(),
                    snapshotPatterns,
                    snapshotTrail,
                    enrichedMetrics,
                    verified.durationMicros()
            );
        }
        return outcome;
    }

    private static String detectExecutionSubstrate() {
        if (System.getProperty("org.graalvm.nativeimage.imagecode") != null) {
            return "GraalVM Native Image (Supersonic Subatomic)";
        }
        return "Java " + Runtime.version().feature() + " HotSpot JVM (Virtual Threads)";
    }
}
