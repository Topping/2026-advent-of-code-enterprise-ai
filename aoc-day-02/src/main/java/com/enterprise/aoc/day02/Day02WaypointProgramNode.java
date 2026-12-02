package com.enterprise.aoc.day02;

import com.enterprise.aoc.patterns.EnterpriseVisitable;
import com.enterprise.aoc.patterns.EnterpriseVisitor;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Objects;

/**
 * Sealed Algebraic Data Type (ADT) representing Day 02 chromatic waypoint program AST nodes.
 */
@TextbookDesignPattern(
        value = DesignPatternType.SEALED_ADT_OUTCOME,
        textbookCitation = "OpenJDK JEP 409/440 — Sealed Interfaces & Record Patterns"
)
public sealed interface Day02WaypointProgramNode
        extends EnterpriseVisitable<Day02WaypointProgramNode>
        permits Day02WaypointProgramNode.WaypointInstructionNode,
                Day02WaypointProgramNode.WaypointTransitionSegmentNode {

    @Override
    default <R> R accept(EnterpriseVisitor<Day02WaypointProgramNode, R> visitor) {
        return visitor.visit(this);
    }

    record WaypointInstructionNode(
            int stepIndex,
            Day02ChromaticWaypointValueObject targetWaypoint
    ) implements Day02WaypointProgramNode {
        public WaypointInstructionNode {
            if (stepIndex < 0) {
                throw new IllegalArgumentException("stepIndex must be non-negative, got: " + stepIndex);
            }
            Objects.requireNonNull(targetWaypoint, "targetWaypoint must not be null");
        }
    }

    record WaypointTransitionSegmentNode(
            int stepIndex,
            Day02ChromaticWaypointValueObject originWaypoint,
            Day02ChromaticWaypointValueObject destinationWaypoint
    ) implements Day02WaypointProgramNode {
        public WaypointTransitionSegmentNode {
            if (stepIndex < 0) {
                throw new IllegalArgumentException("stepIndex must be non-negative, got: " + stepIndex);
            }
            Objects.requireNonNull(originWaypoint, "originWaypoint must not be null");
            Objects.requireNonNull(destinationWaypoint, "destinationWaypoint must not be null");
        }
    }
}
