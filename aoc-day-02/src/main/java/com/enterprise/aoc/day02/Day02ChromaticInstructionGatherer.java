package com.enterprise.aoc.day02;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Gatherer;

/**
 * Java 25 Stream Gatherer (JEP 485) expanding sanitized program lines into sequential
 * non-whitespace chromatic symbols and indexing validated WaypointInstructionNode AST records.
 */
@TextbookDesignPattern(
        value = DesignPatternType.STREAM_GATHERER,
        textbookCitation = "OpenJDK JEP 485 — Stream Gatherers"
)
public final class Day02ChromaticInstructionGatherer {

    private Day02ChromaticInstructionGatherer() {
    }

    public static Gatherer<String, Void, Character> createSymbolTokenizingGatherer() {
        return Gatherer.ofSequential(
                (_, line, downstream) -> {
                    String trimmed = line.trim();
                    for (int i = 0; i < trimmed.length(); i++) {
                        char ch = trimmed.charAt(i);
                        if (!Character.isWhitespace(ch)) {
                            if (!downstream.push(ch)) {
                                return false;
                            }
                        }
                    }
                    return true;
                }
        );
    }

    public static Gatherer<
            Day02ChromaticWaypointValueObject,
            AtomicInteger,
            Day02WaypointProgramNode.WaypointInstructionNode> createInstructionIndexingGatherer() {

        return Gatherer.ofSequential(
                AtomicInteger::new,
                (counter, waypoint, downstream) -> {
                    int index = counter.getAndIncrement();
                    return downstream.push(new Day02WaypointProgramNode.WaypointInstructionNode(index, waypoint));
                },
                (counter, _) -> EnterpriseTelemetryContext.recordIfBound(
                        DesignPatternType.STREAM_GATHERER,
                        "Day02ChromaticInstructionGatherer",
                        "Indexed " + counter.get() + " chromatic waypoint instruction AST nodes via JEP 485"
                )
        );
    }
}
