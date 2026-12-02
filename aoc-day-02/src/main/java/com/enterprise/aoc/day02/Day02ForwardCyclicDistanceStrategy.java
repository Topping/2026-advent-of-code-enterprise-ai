package com.enterprise.aoc.day02;

import com.enterprise.aoc.patterns.EnterpriseMemento;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.Objects;

/**
 * GoF Strategy computing Part 1 strictly-forward cyclic chromatic waypoint distance across the 6-color rail.
 * Enforces program non-emptiness via Day02NonEmptyProgramSpecification and captures a post-traversal GoF Memento.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = {DesignPatternType.STRATEGY, DesignPatternType.MEMENTO},
        textbookCitation = "Gamma et al. (1994) — Strategy (p. 315) & Memento (p. 283)"
)
public class Day02ForwardCyclicDistanceStrategy implements Day02WaypointTraversalStrategy {

    private final Day02WaypointAstVisitor waypointVisitor;
    private final Day02NonEmptyProgramSpecification nonEmptyProgramSpecification;

    protected Day02ForwardCyclicDistanceStrategy() {
        this.waypointVisitor = null;
        this.nonEmptyProgramSpecification = null;
    }

    @Inject
    public Day02ForwardCyclicDistanceStrategy(
            Day02WaypointAstVisitor waypointVisitor,
            Day02NonEmptyProgramSpecification nonEmptyProgramSpecification
    ) {
        this.waypointVisitor = Objects.requireNonNull(waypointVisitor, "waypointVisitor must not be null");
        this.nonEmptyProgramSpecification = Objects.requireNonNull(
                nonEmptyProgramSpecification,
                "nonEmptyProgramSpecification must not be null"
        );
    }

    @Override
    public Day02TraversalDistanceValueObject executeStrategy(Day02WaypointProgramContext context) {
        Objects.requireNonNull(context, "context must not be null");
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.STRATEGY,
                "Day02ForwardCyclicDistanceStrategy",
                "Executing Part 1 strictly-forward cyclic chromatic waypoint traversal strategy"
        );

        if (!nonEmptyProgramSpecification.isSatisfiedBy(context)) {
            throw new IllegalArgumentException(
                    "Program failed Day02NonEmptyProgramSpecification: expected >= 1 chromatic instruction"
            );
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

        EnterpriseMemento<String> postTraversalMemento = EnterpriseMemento.capture(
                currentWaypoint.rawValue() + ":" + totalDistance,
                "Day02ForwardCyclicDistanceStrategy"
        );
        if (!postTraversalMemento.capturedState().endsWith(":" + totalDistance)) {
            throw new IllegalStateException("Post-traversal Memento audit invariant failed");
        }

        return new Day02TraversalDistanceValueObject(totalDistance);
    }
}
