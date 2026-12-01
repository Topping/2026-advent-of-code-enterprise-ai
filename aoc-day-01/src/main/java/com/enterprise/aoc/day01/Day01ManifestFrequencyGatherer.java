package com.enterprise.aoc.day01;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Gatherer;

/**
 * Java 25 Stream Gatherer (JEP 485) folding validated container ID value objects
 * into immutable ContainerFrequencyEntryNode AST records.
 */
@TextbookDesignPattern(
        value = DesignPatternType.STREAM_GATHERER,
        textbookCitation = "OpenJDK JEP 485 — Stream Gatherers"
)
public final class Day01ManifestFrequencyGatherer {

    private Day01ManifestFrequencyGatherer() {
    }

    public static Gatherer<
            Day01ContainerIdValueObject,
            Map<Day01ContainerIdValueObject, Long>,
            Day01ContainerManifestNode.ContainerFrequencyEntryNode> createFrequencyLedgerGatherer() {

        return Gatherer.ofSequential(
                LinkedHashMap::new,
                (state, containerId, _) -> {
                    state.merge(containerId, 1L, Long::sum);
                    return true;
                },
                (state, downstream) -> {
                    EnterpriseTelemetryContext.recordIfBound(
                            DesignPatternType.STREAM_GATHERER,
                            "Day01ManifestFrequencyGatherer",
                            "Gathered " + state.size() + " distinct container frequency ledger entries via JEP 485"
                    );
                    for (Map.Entry<Day01ContainerIdValueObject, Long> entry : state.entrySet()) {
                        if (!downstream.push(new Day01ContainerManifestNode.ContainerFrequencyEntryNode(
                                entry.getKey(),
                                entry.getValue()
                        ))) {
                            break;
                        }
                    }
                }
        );
    }
}
