package com.enterprise.aoc.day01;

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
 * Shared GoF Template Method implementation for Day 01 Dusty Shed container manifest solvers.
 */
@TextbookDesignPattern(
        value = DesignPatternType.TEMPLATE_METHOD,
        textbookCitation = "Gamma et al. (1994) — Template Method (p. 325)"
)
public abstract class AbstractDay01ContainerManifestSolver
        extends AbstractEnterpriseTemplateSolver<PuzzleInputAggregate, Day01ManifestAnalysisContext> {

    private final PuzzleInputRepositoryPort inputRepositoryPort;
    private final ZeroTrustInputSanitizationChainFactory sanitizationChainFactory;
    private final EnterpriseStreamGathererFactory streamGathererFactory;
    private final Day01ContainerIdFlyweightCache containerIdFlyweightCache;
    private final Day01ValidContainerIdSpecification validContainerIdSpecification;
    private final Day01RankingStrategyAbstractFactory rankingStrategyFactory;

    protected AbstractDay01ContainerManifestSolver() {
        this.inputRepositoryPort = null;
        this.sanitizationChainFactory = null;
        this.streamGathererFactory = null;
        this.containerIdFlyweightCache = null;
        this.validContainerIdSpecification = null;
        this.rankingStrategyFactory = null;
    }

    protected AbstractDay01ContainerManifestSolver(
            PuzzleInputRepositoryPort inputRepositoryPort,
            ZeroTrustInputSanitizationChainFactory sanitizationChainFactory,
            EnterpriseStreamGathererFactory streamGathererFactory,
            Day01ContainerIdFlyweightCache containerIdFlyweightCache,
            Day01ValidContainerIdSpecification validContainerIdSpecification,
            Day01RankingStrategyAbstractFactory rankingStrategyFactory
    ) {
        this.inputRepositoryPort = Objects.requireNonNull(inputRepositoryPort, "inputRepositoryPort must not be null");
        this.sanitizationChainFactory = Objects.requireNonNull(sanitizationChainFactory, "sanitizationChainFactory must not be null");
        this.streamGathererFactory = Objects.requireNonNull(streamGathererFactory, "streamGathererFactory must not be null");
        this.containerIdFlyweightCache = Objects.requireNonNull(containerIdFlyweightCache, "containerIdFlyweightCache must not be null");
        this.validContainerIdSpecification = Objects.requireNonNull(validContainerIdSpecification, "validContainerIdSpecification must not be null");
        this.rankingStrategyFactory = Objects.requireNonNull(rankingStrategyFactory, "rankingStrategyFactory must not be null");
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
    protected Day01ManifestAnalysisContext assembleDomainContext(
            PuzzleInputAggregate sanitizedInput,
            PuzzleExecutionRequest request
    ) {
        var contextBuilder = Day01ManifestAnalysisContext.builder(coordinate());

        sanitizedInput.stream()
                .gather(streamGathererFactory.createAuditedNonBlankLineGatherer())
                .map(ImmutablePuzzleLineValueObject::rawValue)
                .map(containerIdFlyweightCache::resolveContainerId)
                .filter(validContainerIdSpecification::isSatisfiedBy)
                .gather(Day01ManifestFrequencyGatherer.createFrequencyLedgerGatherer())
                .forEach(contextBuilder::appendFrequencyNode);

        return contextBuilder.build();
    }

    @Override
    protected String evaluateBusinessLogic(
            Day01ManifestAnalysisContext domainContext,
            PuzzleExecutionRequest request
    ) {
        Day01FrequencyRankingStrategy strategy = rankingStrategyFactory.createProduct(coordinate());
        return strategy.executeStrategy(domainContext).formattedAnswer();
    }
}
