package com.enterprise.aoc.infrastructure;

import com.enterprise.aoc.domain.ImmutablePuzzleLineValueObject;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Gatherer;

/**
 * Factory supplying Java 25 Stream Gatherers (JEP 485) for enterprise-audited stream pipelines.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = {DesignPatternType.STREAM_GATHERER, DesignPatternType.FACTORY_METHOD},
        textbookCitation = "OpenJDK JEP 485 — Stream Gatherers; Gamma et al. (1994) — Factory Method"
)
public class EnterpriseStreamGathererFactory {

    public Gatherer<ImmutablePuzzleLineValueObject, List<ImmutablePuzzleLineValueObject>, ImmutablePuzzleLineValueObject>
    createAuditedNonBlankLineGatherer() {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.STREAM_GATHERER,
                "EnterpriseStreamGathererFactory",
                "Constructed JEP 485 sequential Stream Gatherer"
        );
        return Gatherer.ofSequential(
                ArrayList::new,
                Gatherer.Integrator.ofGreedy((state, element, downstream) -> {
                    if (!element.isBlank()) {
                        state.add(element);
                        return downstream.push(element);
                    }
                    return true;
                }),
                (state, downstream) -> EnterpriseTelemetryContext.recordIfBound(
                        DesignPatternType.STREAM_GATHERER,
                        "EnterpriseStreamGathererFactory",
                        "Stream Gatherer finalized " + state.size() + " non-blank enterprise lines"
                )
        );
    }
}
