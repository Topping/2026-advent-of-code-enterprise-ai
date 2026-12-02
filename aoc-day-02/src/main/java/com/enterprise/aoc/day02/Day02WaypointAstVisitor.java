package com.enterprise.aoc.day02;

import com.enterprise.aoc.patterns.EnterpriseVisitor;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * GoF Visitor evaluating sealed Day 02 chromatic waypoint AST nodes using Java 25 record-pattern switch.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.VISITOR,
        textbookCitation = "Gamma et al. (1994) — Visitor (p. 331)"
)
public class Day02WaypointAstVisitor implements EnterpriseVisitor<Day02WaypointProgramNode, Long> {

    @Override
    public Long visit(Day02WaypointProgramNode element) {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.VISITOR,
                "Day02WaypointAstVisitor",
                "Evaluating Day 02 chromatic waypoint AST node via exhaustive sealed switch"
        );
        return switch (element) {
            case Day02WaypointProgramNode.WaypointInstructionNode(var _, var targetWaypoint) ->
                    (long) targetWaypoint.spectralIndex();
            case Day02WaypointProgramNode.WaypointTransitionSegmentNode(var _, var origin, var destination) -> {
                int cycle = Day02ChromaticWaypointValueObject.SPECTRUM_CYCLE_LENGTH;
                int delta = (destination.spectralIndex() - origin.spectralIndex() + cycle) % cycle;
                yield (long) (delta == 0 ? cycle : delta);
            }
        };
    }
}
