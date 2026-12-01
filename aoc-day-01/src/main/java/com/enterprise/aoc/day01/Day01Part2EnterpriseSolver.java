package com.enterprise.aoc.day01;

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
 * Day 01 Part 2 Solution Bean (Dusty Shed — Bottom-3 Least Frequent Container ID Multiplicative Synergy).
 */
@ApplicationScoped
@EnterpriseDay(day = 1, part = 2)
@TextbookDesignPattern(
        value = DesignPatternType.TEMPLATE_METHOD,
        textbookCitation = "Gamma et al. (1994) — Template Method (p. 325)"
)
public class Day01Part2EnterpriseSolver extends AbstractDay01ContainerManifestSolver {

    private static final PuzzleDayCoordinate COORDINATE = new PuzzleDayCoordinate(2026, 1, 2);

    protected Day01Part2EnterpriseSolver() {
        super();
    }

    @Inject
    public Day01Part2EnterpriseSolver(
            PuzzleInputRepositoryPort inputRepositoryPort,
            ZeroTrustInputSanitizationChainFactory sanitizationChainFactory,
            EnterpriseStreamGathererFactory streamGathererFactory,
            Day01ContainerIdFlyweightCache containerIdFlyweightCache,
            Day01ValidContainerIdSpecification validContainerIdSpecification,
            Day01RankingStrategyAbstractFactory rankingStrategyFactory
    ) {
        super(
                inputRepositoryPort,
                sanitizationChainFactory,
                streamGathererFactory,
                containerIdFlyweightCache,
                validContainerIdSpecification,
                rankingStrategyFactory
        );
    }

    @Override
    public PuzzleDayCoordinate coordinate() {
        return COORDINATE;
    }

    @Override
    @AuditPatternExecution(
            pattern = DesignPatternType.TEMPLATE_METHOD,
            detail = "Quarkus ArC aspect audited Day 01 Part 2 Dusty Shed solver execution"
    )
    public PuzzleExecutionOutcome execute(PuzzleExecutionRequest request) {
        return runTemplatePipeline(request);
    }
}
