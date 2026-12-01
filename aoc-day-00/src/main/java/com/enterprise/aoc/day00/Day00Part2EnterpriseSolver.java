package com.enterprise.aoc.day00;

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
 * Day 00 Part 2 Solution Bean (Mid-Sprint Scope Creep Quadratic Calibration).
 */
@ApplicationScoped
@EnterpriseDay(day = 0, part = 2)
@TextbookDesignPattern(
        value = DesignPatternType.TEMPLATE_METHOD,
        textbookCitation = "Gamma et al. (1994) — Template Method (p. 325)"
)
public class Day00Part2EnterpriseSolver extends AbstractDay00CalibrationSolver {

    private static final PuzzleDayCoordinate COORDINATE = new PuzzleDayCoordinate(2026, 0, 2);

    protected Day00Part2EnterpriseSolver() {
        super();
    }

    @Inject
    public Day00Part2EnterpriseSolver(
            PuzzleInputRepositoryPort inputRepositoryPort,
            ZeroTrustInputSanitizationChainFactory sanitizationChainFactory,
            EnterpriseStreamGathererFactory streamGathererFactory,
            Day00NumericTokenFlyweightCache tokenFlyweightCache,
            PositiveCalibrationSpecification positiveSpecification,
            Day00CalculationStrategyAbstractFactory strategyFactory
    ) {
        super(
                inputRepositoryPort,
                sanitizationChainFactory,
                streamGathererFactory,
                tokenFlyweightCache,
                positiveSpecification,
                strategyFactory
        );
    }

    @Override
    public PuzzleDayCoordinate coordinate() {
        return COORDINATE;
    }

    @Override
    protected boolean useAmplifiedNodes() {
        return true;
    }

    @Override
    @AuditPatternExecution(
            pattern = DesignPatternType.TEMPLATE_METHOD,
            detail = "Quarkus ArC aspect audited Day 00 Part 2 solver execution"
    )
    public PuzzleExecutionOutcome execute(PuzzleExecutionRequest request) {
        return runTemplatePipeline(request);
    }
}
