package com.enterprise.aoc.day00;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.enterprise.aoc.application.EnterprisePuzzleCommandBusMediator;
import com.enterprise.aoc.application.EnterprisePuzzleDeliveryFacade;
import com.enterprise.aoc.domain.EnterpriseDomainEvent;
import com.enterprise.aoc.infrastructure.ClasspathPuzzleInputRepositoryAdapter;
import com.enterprise.aoc.infrastructure.ConsoleExecutiveSummaryReportAdapter;
import com.enterprise.aoc.infrastructure.EnterpriseAiSynergyDecoratorAdapter;
import com.enterprise.aoc.infrastructure.EnterpriseDomainEventAuditObserver;
import com.enterprise.aoc.infrastructure.EnterpriseStreamGathererFactory;
import com.enterprise.aoc.infrastructure.ZeroTrustInputSanitizationChainFactory;
import com.enterprise.aoc.spi.PuzzleDayCoordinate;
import com.enterprise.aoc.spi.PuzzleExecutionOutcome;
import com.enterprise.aoc.spi.PuzzleExecutionRequest;
import jakarta.enterprise.event.Event;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Day00EnterpriseSolutionTest {

    private List<EnterpriseDomainEvent> capturedEvents;
    private EnterprisePuzzleDeliveryFacade deliveryFacade;

    @BeforeEach
    @SuppressWarnings("unchecked")
    void setUp() {
        capturedEvents = new CopyOnWriteArrayList<>();
        var observer = new EnterpriseDomainEventAuditObserver();

        Event<EnterpriseDomainEvent> eventStub = (Event<EnterpriseDomainEvent>) Proxy.newProxyInstance(
                Event.class.getClassLoader(),
                new Class<?>[]{Event.class},
                (proxy, method, args) -> {
                    if ("fire".equals(method.getName()) && args != null && args.length == 1
                            && args[0] instanceof EnterpriseDomainEvent domainEvent) {
                        capturedEvents.add(domainEvent);
                        observer.onDomainEvent(domainEvent);
                    }
                    return null;
                }
        );

        var repository = new ClasspathPuzzleInputRepositoryAdapter(eventStub);
        var sanitizationChainFactory = new ZeroTrustInputSanitizationChainFactory();
        var streamGathererFactory = new EnterpriseStreamGathererFactory();
        var flyweightCache = new Day00NumericTokenFlyweightCache();
        var specification = new PositiveCalibrationSpecification();
        var visitor = new Day00CalibrationAstVisitor();
        var strategyFactory = new Day00CalculationStrategyAbstractFactory(
                new Day00AdditiveCalibrationStrategy(visitor),
                new Day00QuadraticCalibrationStrategy(visitor)
        );

        var part1Solver = new Day00Part1EnterpriseSolver(
                repository,
                sanitizationChainFactory,
                streamGathererFactory,
                flyweightCache,
                specification,
                strategyFactory
        );
        var part2Solver = new Day00Part2EnterpriseSolver(
                repository,
                sanitizationChainFactory,
                streamGathererFactory,
                flyweightCache,
                specification,
                strategyFactory
        );

        deliveryFacade = new EnterprisePuzzleDeliveryFacade(
                List.of(part1Solver, part2Solver),
                new EnterprisePuzzleCommandBusMediator(eventStub),
                new EnterpriseAiSynergyDecoratorAdapter(eventStub),
                new ConsoleExecutiveSummaryReportAdapter()
        );
    }

    @Test
    void part1DeliversCorrectAnswerAndExecutesPatternQuota() {
        var request = new PuzzleExecutionRequest(
                new PuzzleDayCoordinate(2026, 0, 1),
                "inputs/examples/day-00.txt",
                "TEST-D00-P1",
                true,
                8
        );

        PuzzleExecutionOutcome outcome = deliveryFacade.deliverSolution(request);
        var verified = assertInstanceOf(PuzzleExecutionOutcome.VerifiedPuzzleAnswer.class, outcome);

        assertEquals("100", verified.answer());
        assertTrue(verified.executedPatterns().size() >= 10,
                "Expected >= 10 distinct runtime patterns, got: " + verified.executedPatterns());
        assertEquals(3, capturedEvents.size());
    }

    @Test
    void part2DeliversCorrectQuadraticAnswerAndExecutesPatternQuota() {
        var request = new PuzzleExecutionRequest(
                new PuzzleDayCoordinate(2026, 0, 2),
                "inputs/examples/day-00.txt",
                "TEST-D00-P2",
                true,
                8
        );

        PuzzleExecutionOutcome outcome = deliveryFacade.deliverSolution(request);
        var verified = assertInstanceOf(PuzzleExecutionOutcome.VerifiedPuzzleAnswer.class, outcome);

        assertEquals("3000", verified.answer());
        assertTrue(verified.executedPatterns().size() >= 10);
    }

    @Test
    void strictComplianceModeRejectsInsufficientPatternQuota() {
        var request = new PuzzleExecutionRequest(
                new PuzzleDayCoordinate(2026, 0, 1),
                "inputs/examples/day-00.txt",
                "TEST-D00-QUOTA-FAIL",
                true,
                99
        );

        PuzzleExecutionOutcome outcome = deliveryFacade.deliverSolution(request);
        var failure = assertInstanceOf(PuzzleExecutionOutcome.ComplianceAuditFailure.class, outcome);

        assertEquals(99, failure.requiredMinimumPatterns());
        assertTrue(failure.actualExecutedPatterns() < 99);
    }
}
