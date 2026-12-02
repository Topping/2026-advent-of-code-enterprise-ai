package com.enterprise.aoc.day02;

import com.enterprise.aoc.application.PuzzleInputRepositoryPort;
import com.enterprise.aoc.domain.ImmutablePuzzleLineValueObject;
import com.enterprise.aoc.domain.PuzzleInputAggregate;
import com.enterprise.aoc.infrastructure.EnterpriseStreamGathererFactory;
import com.enterprise.aoc.infrastructure.ZeroTrustInputSanitizationChainFactory;
import com.enterprise.aoc.patterns.AbstractEnterpriseTemplateSolver;
import com.enterprise.aoc.patterns.EnterpriseChainHandler;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.PuzzleExecutionRequest;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Objects;

/**
 * Shared GoF Template Method implementation for Day 02 Fulminating Farmland chromatic waypoint solvers.
 */
@TextbookDesignPattern(
        value = DesignPatternType.TEMPLATE_METHOD,
        textbookCitation = "Gamma et al. (1994) — Template Method (p. 325)"
)
public abstract class AbstractDay02WaypointTraversalSolver
        extends AbstractEnterpriseTemplateSolver<PuzzleInputAggregate, Day02WaypointProgramContext> {

    private final PuzzleInputRepositoryPort inputRepositoryPort;
    private final ZeroTrustInputSanitizationChainFactory sanitizationChainFactory;
    private final EnterpriseStreamGathererFactory streamGathererFactory;
    private final Day02ChromaticWaypointFlyweightCache waypointFlyweightCache;
    private final Day02ValidChromaticInstructionSpecification validInstructionSpecification;
    private final Day02TraversalStrategyAbstractFactory strategyAbstractFactory;

    protected AbstractDay02WaypointTraversalSolver() {
        this.inputRepositoryPort = null;
        this.sanitizationChainFactory = null;
        this.streamGathererFactory = null;
        this.waypointFlyweightCache = null;
        this.validInstructionSpecification = null;
        this.strategyAbstractFactory = null;
    }

    protected AbstractDay02WaypointTraversalSolver(
            PuzzleInputRepositoryPort inputRepositoryPort,
            ZeroTrustInputSanitizationChainFactory sanitizationChainFactory,
            EnterpriseStreamGathererFactory streamGathererFactory,
            Day02ChromaticWaypointFlyweightCache waypointFlyweightCache,
            Day02ValidChromaticInstructionSpecification validInstructionSpecification,
            Day02TraversalStrategyAbstractFactory strategyAbstractFactory
    ) {
        this.inputRepositoryPort = Objects.requireNonNull(inputRepositoryPort, "inputRepositoryPort must not be null");
        this.sanitizationChainFactory = Objects.requireNonNull(sanitizationChainFactory, "sanitizationChainFactory must not be null");
        this.streamGathererFactory = Objects.requireNonNull(streamGathererFactory, "streamGathererFactory must not be null");
        this.waypointFlyweightCache = Objects.requireNonNull(waypointFlyweightCache, "waypointFlyweightCache must not be null");
        this.validInstructionSpecification = Objects.requireNonNull(validInstructionSpecification, "validInstructionSpecification must not be null");
        this.strategyAbstractFactory = Objects.requireNonNull(strategyAbstractFactory, "strategyAbstractFactory must not be null");
    }

    @Override
    protected PuzzleInputAggregate acquireAndSanitizeInput(PuzzleExecutionRequest request) {
        PuzzleInputAggregate rawAggregate = inputRepositoryPort.loadInputAggregate(
                coordinate(),
                request.inputResourcePath(),
                request.correlationId()
        );
        EnterpriseChainHandler<PuzzleInputAggregate> chain = sanitizationChainFactory.createSanitizationChain();
        return chain.handle(rawAggregate);
    }

    @Override
    protected Day02WaypointProgramContext assembleDomainContext(
            PuzzleInputAggregate sanitizedInput,
            PuzzleExecutionRequest request
    ) {
        Day02ChromaticWaypointValueObject initialRedWaypoint = waypointFlyweightCache.resolveWaypoint('r');
        var contextBuilder = Day02WaypointProgramContext.builder(coordinate(), initialRedWaypoint);

        sanitizedInput.stream()
                .gather(streamGathererFactory.createAuditedNonBlankLineGatherer())
                .map(ImmutablePuzzleLineValueObject::rawValue)
                .gather(Day02ChromaticInstructionGatherer.createSymbolTokenizingGatherer())
                .map(waypointFlyweightCache::resolveWaypoint)
                .filter(validInstructionSpecification::isSatisfiedBy)
                .gather(Day02ChromaticInstructionGatherer.createInstructionIndexingGatherer())
                .forEach(contextBuilder::appendInstructionNode);

        return contextBuilder.build();
    }

    @Override
    protected String evaluateBusinessLogic(
            Day02WaypointProgramContext domainContext,
            PuzzleExecutionRequest request
    ) {
        Day02WaypointTraversalStrategy strategy = strategyAbstractFactory.createProduct(coordinate());
        return strategy.executeStrategy(domainContext).formattedAnswer();
    }
}
