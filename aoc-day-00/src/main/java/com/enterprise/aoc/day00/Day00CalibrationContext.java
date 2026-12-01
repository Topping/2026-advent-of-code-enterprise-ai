package com.enterprise.aoc.day00;

import com.enterprise.aoc.patterns.EnterpriseFluentBuilder;
import com.enterprise.aoc.patterns.EnterpriseMemento;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.PuzzleDayCoordinate;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Immutable Day 00 execution context assembled via GoF Builder and safeguarded by a GoF Memento snapshot.
 */
@TextbookDesignPattern(
        value = {DesignPatternType.BUILDER, DesignPatternType.MEMENTO},
        textbookCitation = "Gamma et al. (1994) — Builder (p. 97) & Memento (p. 283)"
)
public record Day00CalibrationContext(
        PuzzleDayCoordinate coordinate,
        List<Day00CalibrationNode> nodes,
        EnterpriseMemento<List<Long>> baselineMemento
) {
    public Day00CalibrationContext {
        Objects.requireNonNull(coordinate, "coordinate must not be null");
        nodes = List.copyOf(nodes);
        Objects.requireNonNull(baselineMemento, "baselineMemento must not be null");
    }

    public static Day00CalibrationContextBuilder builder(PuzzleDayCoordinate coordinate) {
        return new Day00CalibrationContextBuilder(coordinate);
    }

    @TextbookDesignPattern(
            value = DesignPatternType.BUILDER,
            textbookCitation = "Gamma et al. (1994) — Builder (p. 97)"
    )
    public static final class Day00CalibrationContextBuilder
            implements EnterpriseFluentBuilder<Day00CalibrationContext> {

        private final PuzzleDayCoordinate coordinate;
        private final List<Day00CalibrationNode> accumulatedNodes = new ArrayList<>();

        private Day00CalibrationContextBuilder(PuzzleDayCoordinate coordinate) {
            this.coordinate = Objects.requireNonNull(coordinate, "coordinate must not be null");
        }

        public Day00CalibrationContextBuilder appendNode(Day00CalibrationNode node) {
            accumulatedNodes.add(Objects.requireNonNull(node, "node must not be null"));
            return this;
        }

        @Override
        public Day00CalibrationContext build() {
            EnterpriseTelemetryContext.recordIfBound(
                    DesignPatternType.BUILDER,
                    "Day00CalibrationContextBuilder",
                    "Assembled immutable Day00CalibrationContext with " + accumulatedNodes.size() + " AST nodes"
            );
            List<Long> rawSnapshot = accumulatedNodes.stream()
                    .map(node -> node.token().rawValue())
                    .toList();
            EnterpriseMemento<List<Long>> memento =
                    EnterpriseMemento.capture(rawSnapshot, "Day00CalibrationContextBuilder");
            return new Day00CalibrationContext(coordinate, accumulatedNodes, memento);
        }
    }
}
