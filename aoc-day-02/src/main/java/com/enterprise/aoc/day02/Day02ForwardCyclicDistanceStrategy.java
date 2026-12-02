package com.enterprise.aoc.day02;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.Objects;

/**
 * GoF Strategy computing Part 1 strictly-forward cyclic chromatic waypoint distance across the 6-color rail.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.STRATEGY,
        textbookCitation = "Gamma et al. (1994) — Strategy (p. 315)"
)
public class Day02ForwardCyclicDistanceStrategy implements Day02WaypointTraversalStrategy {

    private final Day02WaypointAstVisitor waypointVisitor;

    protected Day02ForwardCyclicDistanceStrategy() {
        this.waypointVisitor = null;
    }

    @Inject
    public Day02ForwardCyclicDistanceStrategy(Day02WaypointAstVisitor waypointVisitor) {
        this.waypointVisitor = Objects.requireNonNull(waypointVisitor, "waypointVisitor must not be null");
    }

    @Override
    public Day02TraversalDistanceValueObject executeStrategy(Day02WaypointProgramContext context) {
        Objects.requireNonNull(context, "context must not be null");
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.STRATEGY,
                "Day02ForwardCyclicDistanceStrategy",
                "Executing Part 1 strictly-forward cyclic chromatic waypoint traversal strategy"
        );

        if (context.instructionNodes().isEmpty()) {
            throw new IllegalArgumentException("Chromatic waypoint program must contain at least one instruction");
        }

        Day02ChromaticWaypointValueObject currentWaypoint = context.initialWaypoint();
        long totalDistance = 0L;

        for (var instructionNode : context.instructionNodes()) {
            var transitionNode = new Day02WaypointProgramNode.WaypointTransitionSegmentNode(
                    instructionNode.stepIndex(),
                    currentWaypoint,
                    instructionNode.targetWaypoint()
            );
            long stepDistance = transitionNode.accept(waypointVisitor);
            totalDistance = Math.addExact(totalDistance, stepDistance);
            currentWaypoint = instructionNode.targetWaypoint();
        }

        return new Day02TraversalDistanceValueObject(totalDistance);
    }
}
