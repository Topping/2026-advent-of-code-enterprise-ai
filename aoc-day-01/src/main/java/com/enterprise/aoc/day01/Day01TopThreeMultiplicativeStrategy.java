package com.enterprise.aoc.day01;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * GoF Strategy computing Part 1 Multiplicative Synergy Index from the 3 most common container IDs.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.STRATEGY,
        textbookCitation = "Gamma et al. (1994) — Strategy (p. 315)"
)
public class Day01TopThreeMultiplicativeStrategy implements Day01FrequencyRankingStrategy {

    private static final int TOP_K_CONTAINERS = 3;

    private final Day01ManifestAstVisitor manifestVisitor;

    protected Day01TopThreeMultiplicativeStrategy() {
        this.manifestVisitor = null;
    }

    @Inject
    public Day01TopThreeMultiplicativeStrategy(Day01ManifestAstVisitor manifestVisitor) {
        this.manifestVisitor = Objects.requireNonNull(manifestVisitor, "manifestVisitor must not be null");
    }

    @Override
    public Day01FrequencyProductValueObject executeStrategy(Day01ManifestAnalysisContext context) {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.STRATEGY,
                "Day01TopThreeMultiplicativeStrategy",
                "Executing Part 1 Top-3 container frequency multiplicative strategy"
        );

        List<Day01ContainerManifestNode.ContainerFrequencyEntryNode> entries = context.frequencyNodes();
        if (entries.size() < TOP_K_CONTAINERS) {
            throw new IllegalArgumentException(
                    "Manifest must contain at least " + TOP_K_CONTAINERS + " distinct container IDs, found: " + entries.size()
            );
        }

        List<Day01ContainerManifestNode.ContainerFrequencyEntryNode> rankedTopThree = entries.stream()
                .sorted(Comparator.comparingLong(Day01ContainerManifestNode.ContainerFrequencyEntryNode::frequency)
                        .reversed()
                        .thenComparing(
                                Comparator.comparing(Day01ContainerManifestNode.ContainerFrequencyEntryNode::containerId)
                                        .reversed()
                        ))
                .limit(TOP_K_CONTAINERS)
                .toList();

        long product = 1L;
        for (int index = 0; index < rankedTopThree.size(); index++) {
            var entry = rankedTopThree.get(index);
            var rankedNode = new Day01ContainerManifestNode.ContainerRankedSelectionNode(
                    entry.containerId(),
                    entry.frequency(),
                    index + 1
            );
            long visitedContainerId = rankedNode.accept(manifestVisitor);
            product = Math.multiplyExact(product, visitedContainerId);
        }

        return new Day01FrequencyProductValueObject(product);
    }
}
