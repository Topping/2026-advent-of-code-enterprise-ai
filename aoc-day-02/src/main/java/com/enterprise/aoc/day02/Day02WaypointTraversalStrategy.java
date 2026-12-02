package com.enterprise.aoc.day02;

import com.enterprise.aoc.patterns.EnterpriseStrategy;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;

/**
 * GoF Strategy contract for computing Day 02 Fulminating Farmland chromatic waypoint traversal distances.
 */
@TextbookDesignPattern(
        value = DesignPatternType.STRATEGY,
        textbookCitation = "Gamma et al. (1994) — Strategy (p. 315)"
)
public interface Day02WaypointTraversalStrategy
        extends EnterpriseStrategy<Day02WaypointProgramContext, Day02TraversalDistanceValueObject> {
}
