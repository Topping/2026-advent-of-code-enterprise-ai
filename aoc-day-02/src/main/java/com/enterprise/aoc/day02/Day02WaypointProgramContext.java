package com.enterprise.aoc.day02;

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
 * Immutable Day 02 chromatic waypoint program context assembled via GoF Builder
 * and safeguarded by a baseline GoF Memento snapshot.
 */
@TextbookDesignPattern(
        value = {DesignPatternType.BUILDER, DesignPatternType.MEMENTO},
        textbookCitation = "Gamma et al. (1994) — Builder (p. 97) & Memento (p. 283)"
)
public record Day02WaypointProgramContext(
        PuzzleDayCoordinate coordinate,
        Day02ChromaticWaypointValueObject initialWaypoint,
        List<Day02WaypointProgramNode.WaypointInstructionNode> instructionNodes,
        EnterpriseMemento<String> baselineProgramMemento
) {
    public Day02WaypointProgramContext {
        Objects.requireNonNull(coordinate, "coordinate must not be null");
        Objects.requireNonNull(initialWaypoint, "initialWaypoint must not be null");
        instructionNodes = List.copyOf(instructionNodes);
        Objects.requireNonNull(baselineProgramMemento, "baselineProgramMemento must not be null");
    }

    public static Day02WaypointProgramContextBuilder builder(
            PuzzleDayCoordinate coordinate,
            Day02ChromaticWaypointValueObject initialWaypoint
    ) {
        return new Day02WaypointProgramContextBuilder(coordinate, initialWaypoint);
    }

    @TextbookDesignPattern(
            value = DesignPatternType.BUILDER,
            textbookCitation = "Gamma et al. (1994) — Builder (p. 97)"
    )
    public static final class Day02WaypointProgramContextBuilder
            implements EnterpriseFluentBuilder<Day02WaypointProgramContext> {

        private final PuzzleDayCoordinate coordinate;
        private final Day02ChromaticWaypointValueObject initialWaypoint;
        private final List<Day02WaypointProgramNode.WaypointInstructionNode> instructions = new ArrayList<>();

        private Day02WaypointProgramContextBuilder(
                PuzzleDayCoordinate coordinate,
                Day02ChromaticWaypointValueObject initialWaypoint
        ) {
            this.coordinate = Objects.requireNonNull(coordinate, "coordinate must not be null");
            this.initialWaypoint = Objects.requireNonNull(initialWaypoint, "initialWaypoint must not be null");
        }

        public Day02WaypointProgramContextBuilder appendInstructionNode(
                Day02WaypointProgramNode.WaypointInstructionNode node
        ) {
            instructions.add(Objects.requireNonNull(node, "node must not be null"));
            return this;
        }

        @Override
        public Day02WaypointProgramContext build() {
            EnterpriseTelemetryContext.recordIfBound(
                    DesignPatternType.BUILDER,
                    "Day02WaypointProgramContextBuilder",
                    "Assembled immutable Day02WaypointProgramContext with " + instructions.size() + " chromatic instructions"
            );
            StringBuilder fingerprint = new StringBuilder(instructions.size() + 1);
            fingerprint.append(initialWaypoint.rawValue());
            for (var node : instructions) {
                fingerprint.append(node.targetWaypoint().rawValue());
            }
            EnterpriseMemento<String> memento = EnterpriseMemento.capture(
                    fingerprint.toString(),
                    "Day02WaypointProgramContextBuilder"
            );
            return new Day02WaypointProgramContext(coordinate, initialWaypoint, instructions, memento);
        }
    }
}
