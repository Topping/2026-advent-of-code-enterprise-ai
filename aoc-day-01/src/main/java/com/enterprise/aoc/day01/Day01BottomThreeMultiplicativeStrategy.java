package com.enterprise.aoc.day01;

import com.enterprise.aoc.patterns.EnterpriseMemento;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * GoF Strategy computing Part 2 Multiplicative Synergy Index from the 3 least common container IDs
 * (Thingamabobs, Thingamajigs, and Screws). Enforces cardinality via Day01MinimumCardinalitySpecification
 * and captures a post-ranking GoF Memento audit checkpoint.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = {DesignPatternType.STRATEGY, DesignPatternType.MEMENTO},
        textbookCitation = "Gamma et al. (1994) — Strategy (p. 315) & Memento (p. 283)"
)
public class Day01BottomThreeMultiplicativeStrategy implements Day01FrequencyRankingStrategy {

    private static final int BOTTOM_K_CONTAINERS = 3;

    private final Day01ManifestAstVisitor manifestVisitor;
    private final Day01MinimumCardinalitySpecification minimumCardinalitySpecification;

    protected Day01BottomThreeMultiplicativeStrategy() {
        this.manifestVisitor = null;
        this.minimumCardinalitySpecification = null;
    }

    @Inject
    public Day01BottomThreeMultiplicativeStrategy(
            Day01ManifestAstVisitor manifestVisitor,
            Day01MinimumCardinalitySpecification minimumCardinalitySpecification
    ) {
        this.manifestVisitor = Objects.requireNonNull(manifestVisitor, "manifestVisitor must not be null");
        this.minimumCardinalitySpecification = Objects.requireNonNull(
                minimumCardinalitySpecification,
                "minimumCardinalitySpecification must not be null"
        );
    }

    @Override
    public Day01FrequencyProductValueObject executeStrategy(Day01ManifestAnalysisContext context) {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.STRATEGY,
                "Day01BottomThreeMultiplicativeStrategy",
                "Executing Part 2 Bottom-3 least-frequent container multiplicative strategy"
        );

        if (!minimumCardinalitySpecification.isSatisfiedBy(context)) {
            throw new IllegalArgumentException(
                    "Manifest failed Day01MinimumCardinalitySpecification: expected >= "
                            + BOTTOM_K_CONTAINERS + " distinct container IDs, found " + context.frequencyNodes().size()
            );
        }

        List<Day01ContainerManifestNode.ContainerFrequencyEntryNode> rankedBottomThree = context.frequencyNodes().stream()
                .sorted(Comparator.comparingLong(Day01ContainerManifestNode.ContainerFrequencyEntryNode::frequency)
                        .thenComparing(Day01ContainerManifestNode.ContainerFrequencyEntryNode::containerId))
                .limit(BOTTOM_K_CONTAINERS)
                .toList();

        List<Long> rankedContainerIds = rankedBottomThree.stream()
                .map(entry -> entry.containerId().rawValue())
                .toList();
        EnterpriseMemento<List<Long>> postRankingMemento = EnterpriseMemento.capture(
                rankedContainerIds,
                "Day01BottomThreeMultiplicativeStrategy"
        );

        long product = 1L;
        for (int index = 0; index < rankedBottomThree.size(); index++) {
            var entry = rankedBottomThree.get(index);
            var rankedNode = new Day01ContainerManifestNode.ContainerRankedSelectionNode(
                    entry.containerId(),
                    entry.frequency(),
                    index + 1
            );
            long visitedContainerId = rankedNode.accept(manifestVisitor);
            product = Math.multiplyExact(product, visitedContainerId);
        }

        if (postRankingMemento.capturedState().size() != BOTTOM_K_CONTAINERS) {
            throw new IllegalStateException("Post-ranking Memento audit invariant failed");
        }

        return new Day01FrequencyProductValueObject(product);
    }
}
