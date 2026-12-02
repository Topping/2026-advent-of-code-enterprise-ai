package com.enterprise.aoc.day02;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class Day02EnterpriseSolutionTest {

    private List<EnterpriseDomainEvent> capturedEvents;
    private EnterprisePuzzleDeliveryFacade deliveryFacade;
    private Day02ForwardCyclicDistanceStrategy forwardStrategy;
    private Day02ChromaticWaypointFlyweightCache flyweightCache;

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
        flyweightCache = new Day02ChromaticWaypointFlyweightCache();
        var validInstructionSpecification = new Day02ValidChromaticInstructionSpecification();
        var nonEmptyProgramSpecification = new Day02NonEmptyProgramSpecification();
        var visitor = new Day02WaypointAstVisitor();
        forwardStrategy = new Day02ForwardCyclicDistanceStrategy(visitor, nonEmptyProgramSpecification);
        var strategyFactory = new Day02TraversalStrategyAbstractFactory(forwardStrategy);

        var part1Solver = new Day02Part1EnterpriseSolver(
                repository,
                sanitizationChainFactory,
                streamGathererFactory,
                flyweightCache,
                validInstructionSpecification,
                strategyFactory
        );

        deliveryFacade = new EnterprisePuzzleDeliveryFacade(
                List.of(part1Solver),
                new EnterprisePuzzleCommandBusMediator(eventStub),
                new EnterpriseAiSynergyDecoratorAdapter(eventStub),
                new ConsoleExecutiveSummaryReportAdapter()
        );
    }

    @Test
    void part1DeliversVerifiedSampleAnswerAndExecutesPatternQuota() {
        var request = new PuzzleExecutionRequest(
                new PuzzleDayCoordinate(2026, 2, 1),
                "inputs/examples/day-02.txt",
                "TEST-D02-P1",
                true,
                8
        );

        PuzzleExecutionOutcome outcome = deliveryFacade.deliverSolution(request);
        var verified = assertInstanceOf(PuzzleExecutionOutcome.VerifiedPuzzleAnswer.class, outcome);

        assertEquals("16", verified.answer());
        assertTrue(verified.executedPatterns().size() >= 10,
                "Expected >= 10 distinct runtime patterns, got: " + verified.executedPatterns());
        assertEquals(3, capturedEvents.size());
    }

    @ParameterizedTest
    @CsvSource({
            "obbvb, 16",
            "roygbv, 11",
            "vbgyor, 30",
            "vvvvvv, 35",
            "r, 6",
            "o, 1"
    })
    void part1ForwardStrategyMatchesAllPublishedExamples(String program, String expectedDistance) {
        var builder = Day02WaypointProgramContext.builder(
                new PuzzleDayCoordinate(2026, 2, 1),
                flyweightCache.resolveWaypoint('r')
        );
        for (int i = 0; i < program.length(); i++) {
            builder.appendInstructionNode(new Day02WaypointProgramNode.WaypointInstructionNode(
                    i,
                    flyweightCache.resolveWaypoint(program.charAt(i))
            ));
        }

        Day02TraversalDistanceValueObject result = forwardStrategy.executeStrategy(builder.build());
        assertEquals(expectedDistance, result.formattedAnswer());
    }

    @Test
    void strictComplianceModeRejectsInsufficientPatternQuota() {
        var request = new PuzzleExecutionRequest(
                new PuzzleDayCoordinate(2026, 2, 1),
                "inputs/examples/day-02.txt",
                "TEST-D02-QUOTA-FAIL",
                true,
                99
        );

        PuzzleExecutionOutcome outcome = deliveryFacade.deliverSolution(request);
        var failure = assertInstanceOf(PuzzleExecutionOutcome.ComplianceAuditFailure.class, outcome);

        assertEquals(99, failure.requiredMinimumPatterns());
        assertTrue(failure.actualExecutedPatterns() < 99);
    }

    @Test
    void flexibleConstructorGuardsRejectInvalidSymbolsAndNegativeDistances() {
        assertThrows(IllegalArgumentException.class, () -> new Day02ChromaticWaypointValueObject('x'));
        assertThrows(IllegalArgumentException.class, () -> new Day02ChromaticWaypointValueObject(' '));
        assertThrows(IllegalArgumentException.class, () -> new Day02TraversalDistanceValueObject(-1L));
    }

    @Test
    void flyweightCacheInternsCanonicalWaypointsCaseInsensitively() {
        var lower = flyweightCache.resolveWaypoint('v');
        var upper = flyweightCache.resolveWaypoint('V');
        assertSame(lower, upper, "Flyweight cache must return identical interned reference");
        assertEquals(5, lower.spectralIndex());
    }

    @Test
    void forwardStrategyRejectsEmptyProgram() {
        var emptyContext = Day02WaypointProgramContext.builder(
                new PuzzleDayCoordinate(2026, 2, 1),
                flyweightCache.resolveWaypoint('r')
        ).build();

        assertThrows(IllegalArgumentException.class, () -> forwardStrategy.executeStrategy(emptyContext));
    }
}
