package com.enterprise.aoc.application;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.PuzzleDayCoordinate;
import com.enterprise.aoc.spi.PuzzleExecutionOutcome;
import com.enterprise.aoc.spi.PuzzleExecutionRequest;
import com.enterprise.aoc.spi.PuzzleSolutionPort;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import io.quarkus.arc.All;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * GoF Facade providing a unified corporate entry point for delivering any Advent of Code day/part.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.FACADE,
        textbookCitation = "Gamma et al. (1994) — Facade (p. 185)"
)
public class EnterprisePuzzleDeliveryFacade {

    private final Map<PuzzleDayCoordinate, PuzzleSolutionPort> solutionRegistry;
    private final EnterprisePuzzleCommandBusMediator commandBusMediator;
    private final PuzzleSolutionDecoratorPort solutionDecoratorPort;
    private final EnterpriseExecutiveReportPort executiveReportPort;

    @Inject
    public EnterprisePuzzleDeliveryFacade(
            @All List<PuzzleSolutionPort> solutionPorts,
            EnterprisePuzzleCommandBusMediator commandBusMediator,
            PuzzleSolutionDecoratorPort solutionDecoratorPort,
            EnterpriseExecutiveReportPort executiveReportPort
    ) {
        Objects.requireNonNull(solutionPorts, "solutionPorts must not be null");
        this.solutionRegistry = solutionPorts.stream()
                .collect(Collectors.toUnmodifiableMap(
                        PuzzleSolutionPort::coordinate,
                        Function.identity()
                ));
        this.commandBusMediator = Objects.requireNonNull(commandBusMediator, "commandBusMediator must not be null");
        this.solutionDecoratorPort = Objects.requireNonNull(solutionDecoratorPort, "solutionDecoratorPort must not be null");
        this.executiveReportPort = Objects.requireNonNull(executiveReportPort, "executiveReportPort must not be null");
    }

    public PuzzleExecutionOutcome deliverSolution(PuzzleExecutionRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        PuzzleSolutionPort targetPort = solutionRegistry.get(request.coordinate());
        if (targetPort == null) {
            return new PuzzleExecutionOutcome.GovernanceViolationOutcome(
                    request.coordinate(),
                    request.correlationId(),
                    "DAY_NOT_REGISTERED",
                    "No enterprise PuzzleSolutionPort bean registered for " + request.coordinate().formattedCode(),
                    Collections.emptySet()
            );
        }

        PuzzleSolutionPort decoratedPort = solutionDecoratorPort.decorate(targetPort);
        PuzzleSolutionPort facadeTrackedPort = new FacadeTelemetryDelegatingPort(decoratedPort);
        ExecutePuzzleCqrsCommand command = new ExecutePuzzleCqrsCommand(request, facadeTrackedPort);
        return commandBusMediator.dispatch(command);
    }

    public String formatExecutiveReport(PuzzleExecutionOutcome outcome) {
        return executiveReportPort.renderExecutiveReport(outcome);
    }

    private record FacadeTelemetryDelegatingPort(PuzzleSolutionPort delegate) implements PuzzleSolutionPort {
        @Override
        public PuzzleDayCoordinate coordinate() {
            return delegate.coordinate();
        }

        @Override
        public PuzzleExecutionOutcome execute(PuzzleExecutionRequest request) {
            EnterpriseTelemetryContext.recordIfBound(
                    DesignPatternType.FACADE,
                    "EnterprisePuzzleDeliveryFacade",
                    "Orchestrated facade delivery for " + request.coordinate().formattedCode()
            );
            return delegate.execute(request);
        }
    }
}
