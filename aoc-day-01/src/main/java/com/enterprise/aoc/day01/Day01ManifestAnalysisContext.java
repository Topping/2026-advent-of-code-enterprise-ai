package com.enterprise.aoc.day01;

import com.enterprise.aoc.patterns.EnterpriseFluentBuilder;
import com.enterprise.aoc.patterns.EnterpriseMemento;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.PuzzleDayCoordinate;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Immutable Day 01 manifest analysis context assembled via GoF Builder and safeguarded by a GoF Memento snapshot.
 */
@TextbookDesignPattern(
        value = {DesignPatternType.BUILDER, DesignPatternType.MEMENTO},
        textbookCitation = "Gamma et al. (1994) — Builder (p. 97) & Memento (p. 283)"
)
public record Day01ManifestAnalysisContext(
        PuzzleDayCoordinate coordinate,
        List<Day01ContainerManifestNode.ContainerFrequencyEntryNode> frequencyNodes,
        EnterpriseMemento<Map<Long, Long>> baselineFrequencyMemento
) {
    public Day01ManifestAnalysisContext {
        Objects.requireNonNull(coordinate, "coordinate must not be null");
        frequencyNodes = List.copyOf(frequencyNodes);
        Objects.requireNonNull(baselineFrequencyMemento, "baselineFrequencyMemento must not be null");
    }

    public static Day01ManifestAnalysisContextBuilder builder(PuzzleDayCoordinate coordinate) {
        return new Day01ManifestAnalysisContextBuilder(coordinate);
    }

    @TextbookDesignPattern(
            value = DesignPatternType.BUILDER,
            textbookCitation = "Gamma et al. (1994) — Builder (p. 97)"
    )
    public static final class Day01ManifestAnalysisContextBuilder
            implements EnterpriseFluentBuilder<Day01ManifestAnalysisContext> {

        private final PuzzleDayCoordinate coordinate;
        private final List<Day01ContainerManifestNode.ContainerFrequencyEntryNode> entries = new ArrayList<>();

        private Day01ManifestAnalysisContextBuilder(PuzzleDayCoordinate coordinate) {
            this.coordinate = Objects.requireNonNull(coordinate, "coordinate must not be null");
        }

        public Day01ManifestAnalysisContextBuilder appendFrequencyNode(
                Day01ContainerManifestNode.ContainerFrequencyEntryNode node
        ) {
            entries.add(Objects.requireNonNull(node, "node must not be null"));
            return this;
        }

        @Override
        public Day01ManifestAnalysisContext build() {
            EnterpriseTelemetryContext.recordIfBound(
                    DesignPatternType.BUILDER,
                    "Day01ManifestAnalysisContextBuilder",
                    "Assembled immutable Day01ManifestAnalysisContext with " + entries.size() + " distinct container SKUs"
            );
            Map<Long, Long> snapshot = new LinkedHashMap<>();
            for (var node : entries) {
                snapshot.put(node.containerId().rawValue(), node.frequency());
            }
            EnterpriseMemento<Map<Long, Long>> memento = EnterpriseMemento.capture(
                    Map.copyOf(snapshot),
                    "Day01ManifestAnalysisContextBuilder"
            );
            return new Day01ManifestAnalysisContext(coordinate, entries, memento);
        }
    }
}
