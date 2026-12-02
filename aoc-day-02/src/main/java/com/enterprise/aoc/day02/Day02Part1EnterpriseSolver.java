package com.enterprise.aoc.day02;

import com.enterprise.aoc.application.PuzzleInputRepositoryPort;
import com.enterprise.aoc.infrastructure.EnterpriseStreamGathererFactory;
import com.enterprise.aoc.infrastructure.ZeroTrustInputSanitizationChainFactory;
import com.enterprise.aoc.spi.AuditPatternExecution;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseDay;
import com.enterprise.aoc.spi.PuzzleDayCoordinate;
import com.enterprise.aoc.spi.PuzzleExecutionOutcome;
import com.enterprise.aoc.spi.PuzzleExecutionRequest;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Day 02 Part 1 Solution Bean (Fulminating Farmland — Strictly-Forward Cyclic Chromatic Waypoint Traversal).
 */
@ApplicationScoped
@EnterpriseDay(day = 2, part = 1)
@TextbookDesignPattern(
        value = DesignPatternType.TEMPLATE_METHOD,
        textbookCitation = "Gamma et al. (1994) — Template Method (p. 325)"
)
public class Day02Part1EnterpriseSolver extends AbstractDay02WaypointTraversalSolver {

    private static final PuzzleDayCoordinate COORDINATE = new PuzzleDayCoordinate(2026, 2, 1);

    protected Day02Part1EnterpriseSolver() {
        super();
    }

    @Inject
    public Day02Part1EnterpriseSolver(
            PuzzleInputRepositoryPort inputRepositoryPort,
            ZeroTrustInputSanitizationChainFactory sanitizationChainFactory,
            EnterpriseStreamGathererFactory streamGathererFactory,
            Day02ChromaticWaypointFlyweightCache waypointFlyweightCache,
            Day02ValidChromaticInstructionSpecification validInstructionSpecification,
            Day02TraversalStrategyAbstractFactory strategyAbstractFactory
    ) {
        super(
                inputRepositoryPort,
                sanitizationChainFactory,
                streamGathererFactory,
                waypointFlyweightCache,
                validInstructionSpecification,
                strategyAbstractFactory
        );
    }

    @Override
    public PuzzleDayCoordinate coordinate() {
        return COORDINATE;
    }

    @Override
    @AuditPatternExecution(
            pattern = DesignPatternType.TEMPLATE_METHOD,
            detail = "Quarkus ArC aspect audited Day 02 Part 1 Fulminating Farmland solver execution"
    )
    public PuzzleExecutionOutcome execute(PuzzleExecutionRequest request) {
        return runTemplatePipeline(request);
    }
}
