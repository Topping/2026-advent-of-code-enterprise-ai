package com.enterprise.aoc.day01;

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

class Day01EnterpriseSolutionTest {

    private List<EnterpriseDomainEvent> capturedEvents;
    private EnterprisePuzzleDeliveryFacade deliveryFacade;
    private Day01TopThreeMultiplicativeStrategy topThreeStrategy;
    private Day01ContainerIdFlyweightCache flyweightCache;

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
        flyweightCache = new Day01ContainerIdFlyweightCache();
        var validIdSpecification = new Day01ValidContainerIdSpecification();
        var minCardinalitySpecification = new Day01MinimumCardinalitySpecification();
        var visitor = new Day01ManifestAstVisitor();
        topThreeStrategy = new Day01TopThreeMultiplicativeStrategy(visitor, minCardinalitySpecification);
        var bottomThreeStrategy = new Day01BottomThreeMultiplicativeStrategy(visitor, minCardinalitySpecification);
        var strategyFactory = new Day01RankingStrategyAbstractFactory(topThreeStrategy, bottomThreeStrategy);

        var part1Solver = new Day01Part1EnterpriseSolver(
                repository,
                sanitizationChainFactory,
                streamGathererFactory,
                flyweightCache,
                validIdSpecification,
                strategyFactory
        );
        var part2Solver = new Day01Part2EnterpriseSolver(
                repository,
                sanitizationChainFactory,
                streamGathererFactory,
                flyweightCache,
                validIdSpecification,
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
    void part1DeliversVerifiedSampleAnswerAndExecutesPatternQuota() {
        var request = new PuzzleExecutionRequest(
                new PuzzleDayCoordinate(2026, 1, 1),
                "inputs/examples/day-01.txt",
                "TEST-D01-P1",
                true,
                8
        );

        PuzzleExecutionOutcome outcome = deliveryFacade.deliverSolution(request);
        var verified = assertInstanceOf(PuzzleExecutionOutcome.VerifiedPuzzleAnswer.class, outcome);

        assertEquals("186276", verified.answer());
        assertTrue(verified.executedPatterns().size() >= 10,
                "Expected >= 10 distinct runtime patterns, got: " + verified.executedPatterns());
        assertEquals(3, capturedEvents.size());
    }

    @Test
    void part2DeliversVerifiedSampleAnswerAndExecutesPatternQuota() {
        var request = new PuzzleExecutionRequest(
                new PuzzleDayCoordinate(2026, 1, 2),
                "inputs/examples/day-01.txt",
                "TEST-D01-P2",
                true,
                8
        );

        PuzzleExecutionOutcome outcome = deliveryFacade.deliverSolution(request);
        var verified = assertInstanceOf(PuzzleExecutionOutcome.VerifiedPuzzleAnswer.class, outcome);

        assertEquals("193050", verified.answer());
        assertTrue(verified.executedPatterns().size() >= 10,
                "Expected >= 10 distinct runtime patterns, got: " + verified.executedPatterns());
        assertEquals(3, capturedEvents.size());
    }

    @Test
    void strictComplianceModeRejectsInsufficientPatternQuota() {
        var request = new PuzzleExecutionRequest(
                new PuzzleDayCoordinate(2026, 1, 1),
                "inputs/examples/day-01.txt",
                "TEST-D01-QUOTA-FAIL",
                true,
                99
        );

        PuzzleExecutionOutcome outcome = deliveryFacade.deliverSolution(request);
        var failure = assertInstanceOf(PuzzleExecutionOutcome.ComplianceAuditFailure.class, outcome);

        assertEquals(99, failure.requiredMinimumPatterns());
        assertTrue(failure.actualExecutedPatterns() < 99);
    }

    @Test
    void minimumCardinalitySpecificationRejectsFewerThanThreeDistinctContainerIds() {
        var context = Day01ManifestAnalysisContext.builder(new PuzzleDayCoordinate(2026, 1, 1))
                .appendFrequencyNode(new Day01ContainerManifestNode.ContainerFrequencyEntryNode(
                        new Day01ContainerIdValueObject(57L), 5L))
                .appendFrequencyNode(new Day01ContainerManifestNode.ContainerFrequencyEntryNode(
                        new Day01ContainerIdValueObject(43L), 4L))
                .build();

        assertThrows(IllegalArgumentException.class, () -> topThreeStrategy.executeStrategy(context));
    }

    @Test
    void flexibleConstructorGuardRejectsNonPositiveContainerIds() {
        assertThrows(IllegalArgumentException.class, () -> new Day01ContainerIdValueObject(0L));
        assertThrows(IllegalArgumentException.class, () -> new Day01ContainerIdValueObject(-42L));
    }

    @Test
    void multiplicativeStrategyProtectsAgainstLongOverflow() {
        var context = Day01ManifestAnalysisContext.builder(new PuzzleDayCoordinate(2026, 1, 1))
                .appendFrequencyNode(new Day01ContainerManifestNode.ContainerFrequencyEntryNode(
                        new Day01ContainerIdValueObject(10_000_000L), 5L))
                .appendFrequencyNode(new Day01ContainerManifestNode.ContainerFrequencyEntryNode(
                        new Day01ContainerIdValueObject(10_000_000L), 4L))
                .appendFrequencyNode(new Day01ContainerManifestNode.ContainerFrequencyEntryNode(
                        new Day01ContainerIdValueObject(10_000_000L), 3L))
                .build();

        assertThrows(ArithmeticException.class, () -> topThreeStrategy.executeStrategy(context));
    }

    @Test
    void deterministicTieBreakingAndFlyweightInterningWorkCorrectly() {
        var first = flyweightCache.resolveContainerId(" 57 ");
        var second = flyweightCache.resolveContainerId("57");
        assertSame(first, second, "Flyweight cache must return identical interned reference");

        var context = Day01ManifestAnalysisContext.builder(new PuzzleDayCoordinate(2026, 1, 1))
                .appendFrequencyNode(new Day01ContainerManifestNode.ContainerFrequencyEntryNode(
                        new Day01ContainerIdValueObject(10L), 3L))
                .appendFrequencyNode(new Day01ContainerManifestNode.ContainerFrequencyEntryNode(
                        new Day01ContainerIdValueObject(20L), 3L))
                .appendFrequencyNode(new Day01ContainerManifestNode.ContainerFrequencyEntryNode(
                        new Day01ContainerIdValueObject(30L), 3L))
                .appendFrequencyNode(new Day01ContainerManifestNode.ContainerFrequencyEntryNode(
                        new Day01ContainerIdValueObject(5L), 3L))
                .build();

        Day01FrequencyProductValueObject result = topThreeStrategy.executeStrategy(context);
        assertEquals("6000", result.formattedAnswer());
    }
}
