package com.enterprise.aoc.day00;

import com.enterprise.aoc.application.PuzzleInputRepositoryPort;
import com.enterprise.aoc.domain.ImmutableNumericTokenValueObject;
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
 * Shared GoF Template Method implementation for Day 00 calibration parts,
 * avoiding code duplication while enforcing full multi-pattern indirection.
 */
@TextbookDesignPattern(
        value = DesignPatternType.TEMPLATE_METHOD,
        textbookCitation = "Gamma et al. (1994) — Template Method (p. 325)"
)
public abstract class AbstractDay00CalibrationSolver
        extends AbstractEnterpriseTemplateSolver<PuzzleInputAggregate, Day00CalibrationContext> {

    private final PuzzleInputRepositoryPort inputRepositoryPort;
    private final ZeroTrustInputSanitizationChainFactory sanitizationChainFactory;
    private final EnterpriseStreamGathererFactory streamGathererFactory;
    private final Day00NumericTokenFlyweightCache tokenFlyweightCache;
    private final PositiveCalibrationSpecification positiveSpecification;
    private final Day00CalculationStrategyAbstractFactory strategyFactory;

    protected AbstractDay00CalibrationSolver() {
        this.inputRepositoryPort = null;
        this.sanitizationChainFactory = null;
        this.streamGathererFactory = null;
        this.tokenFlyweightCache = null;
        this.positiveSpecification = null;
        this.strategyFactory = null;
    }

    protected AbstractDay00CalibrationSolver(
            PuzzleInputRepositoryPort inputRepositoryPort,
            ZeroTrustInputSanitizationChainFactory sanitizationChainFactory,
            EnterpriseStreamGathererFactory streamGathererFactory,
            Day00NumericTokenFlyweightCache tokenFlyweightCache,
            PositiveCalibrationSpecification positiveSpecification,
            Day00CalculationStrategyAbstractFactory strategyFactory
    ) {
        this.inputRepositoryPort = Objects.requireNonNull(inputRepositoryPort, "inputRepositoryPort must not be null");
        this.sanitizationChainFactory = Objects.requireNonNull(sanitizationChainFactory, "sanitizationChainFactory must not be null");
        this.streamGathererFactory = Objects.requireNonNull(streamGathererFactory, "streamGathererFactory must not be null");
        this.tokenFlyweightCache = Objects.requireNonNull(tokenFlyweightCache, "tokenFlyweightCache must not be null");
        this.positiveSpecification = Objects.requireNonNull(positiveSpecification, "positiveSpecification must not be null");
        this.strategyFactory = Objects.requireNonNull(strategyFactory, "strategyFactory must not be null");
    }

    protected abstract boolean useAmplifiedNodes();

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
    protected Day00CalibrationContext assembleDomainContext(
            PuzzleInputAggregate sanitizedInput,
            PuzzleExecutionRequest request
    ) {
        var contextBuilder = Day00CalibrationContext.builder(coordinate());

        sanitizedInput.stream()
                .gather(streamGathererFactory.createAuditedNonBlankLineGatherer())
                .map(ImmutablePuzzleLineValueObject::rawValue)
                .map(tokenFlyweightCache::resolveToken)
                .filter(positiveSpecification::isSatisfiedBy)
                .map(this::toCalibrationNode)
                .forEach(contextBuilder::appendNode);

        return contextBuilder.build();
    }

    @Override
    protected String evaluateBusinessLogic(
            Day00CalibrationContext domainContext,
            PuzzleExecutionRequest request
    ) {
        Day00CalibrationStrategy strategy = strategyFactory.createProduct(coordinate());
        return strategy.executeStrategy(domainContext).rawValue();
    }

    private Day00CalibrationNode toCalibrationNode(ImmutableNumericTokenValueObject token) {
        return useAmplifiedNodes()
                ? new Day00CalibrationNode.AmplifiedCalibrationSignalNode(token)
                : new Day00CalibrationNode.StandardCalibrationSignalNode(token);
    }
}
