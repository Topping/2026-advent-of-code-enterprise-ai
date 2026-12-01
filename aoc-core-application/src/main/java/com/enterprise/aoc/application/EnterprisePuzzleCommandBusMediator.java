package com.enterprise.aoc.application;

import com.enterprise.aoc.domain.EnterpriseDomainEvent;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.PatternExecutionAuditSession;
import com.enterprise.aoc.spi.PuzzleExecutionOutcome;
import com.enterprise.aoc.spi.PuzzleExecutionRequest;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Mediator orchestrating CQRS Command execution inside a Java 25 Virtual Thread
 * bound to a ScopedValue PatternExecutionAuditSession, enforcing runtime pattern quotas.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = {
                DesignPatternType.MEDIATOR,
                DesignPatternType.SCOPED_VALUE_CONTEXT,
                DesignPatternType.VIRTUAL_THREAD_EXECUTOR
        },
        textbookCitation = "Gamma et al. (1994) — Mediator; OpenJDK JEP 444 & JEP 506"
)
public class EnterprisePuzzleCommandBusMediator {

    private final Event<EnterpriseDomainEvent> domainEventBus;

    @Inject
    public EnterprisePuzzleCommandBusMediator(Event<EnterpriseDomainEvent> domainEventBus) {
        this.domainEventBus = Objects.requireNonNull(domainEventBus, "domainEventBus must not be null");
    }

    public PuzzleExecutionOutcome dispatch(ExecutePuzzleCqrsCommand command) {
        Objects.requireNonNull(command, "command must not be null");
        PuzzleExecutionRequest request = command.request();
        PatternExecutionAuditSession session = new PatternExecutionAuditSession(request.correlationId());

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<PuzzleExecutionOutcome> future = executor.submit(() ->
                    ScopedValue.where(EnterpriseTelemetryContext.CURRENT_SESSION, session).call(() -> {
                        session.recordInvocation(
                                DesignPatternType.MEDIATOR,
                                "EnterprisePuzzleCommandBusMediator",
                                "Mediated command dispatch for " + request.coordinate().formattedCode()
                        );
                        session.recordInvocation(
                                DesignPatternType.SCOPED_VALUE_CONTEXT,
                                "EnterpriseTelemetryContext",
                                "Bound JEP 506 ScopedValue audit session"
                        );
                        session.recordInvocation(
                                DesignPatternType.VIRTUAL_THREAD_EXECUTOR,
                                "VirtualThreadExecutor",
                                "Executing inside Java Virtual Thread"
                        );

                        PuzzleExecutionOutcome outcome = command.execute();

                        if (outcome instanceof PuzzleExecutionOutcome.VerifiedPuzzleAnswer verified) {
                            domainEventBus.fire(new EnterpriseDomainEvent.PuzzleComputationCompletedEvent(
                                    verified.coordinate(),
                                    verified.answer(),
                                    session.distinctPatternsExecuted().size(),
                                    request.correlationId()
                            ));

                            // Re-snapshot audit session after domain observers and decorators finish
                            var finalPatterns = session.distinctPatternsExecuted();
                            var finalTrail = session.invocationTimeline();

                            if (request.strictComplianceMode()
                                    && !session.meetsQuota(request.minimumPatternQuota())) {
                                return new PuzzleExecutionOutcome.ComplianceAuditFailure(
                                        verified.coordinate(),
                                        request.correlationId(),
                                        request.minimumPatternQuota(),
                                        finalPatterns.size(),
                                        finalPatterns
                                );
                            }

                            return new PuzzleExecutionOutcome.VerifiedPuzzleAnswer(
                                    verified.coordinate(),
                                    verified.answer(),
                                    verified.correlationId(),
                                    finalPatterns,
                                    finalTrail,
                                    verified.aiSynergyMetrics(),
                                    verified.durationMicros()
                            );
                        }

                        return outcome;
                    })
            );

            return future.get();
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            return new PuzzleExecutionOutcome.GovernanceViolationOutcome(
                    request.coordinate(),
                    request.correlationId(),
                    "VIRTUAL_THREAD_INTERRUPTED",
                    "Virtual thread execution was interrupted: " + interrupted.getMessage(),
                    session.distinctPatternsExecuted()
            );
        } catch (ExecutionException executionException) {
            Throwable cause = executionException.getCause();
            if (cause instanceof RuntimeException runtimeException) {
                throw runtimeException;
            }
            throw new IllegalStateException("Enterprise Command Bus execution failure", cause);
        }
    }
}
