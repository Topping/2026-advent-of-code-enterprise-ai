package com.enterprise.aoc.infrastructure;

import com.enterprise.aoc.domain.EnterpriseDomainEvent;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

/**
 * GoF Observer listening to sealed EnterpriseDomainEvent messages on the Quarkus CDI Event Bus.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.OBSERVER,
        textbookCitation = "Gamma et al. (1994) — Observer (p. 293)"
)
public class EnterpriseDomainEventAuditObserver {

    public void onDomainEvent(@Observes EnterpriseDomainEvent event) {
        String detail = switch (event) {
            case EnterpriseDomainEvent.PuzzleIngestionCompletedEvent(var coord, var lineCount, var corrId) ->
                    "Observed ingestion of " + lineCount + " lines for " + coord.formattedCode() + " [" + corrId + "]";
            case EnterpriseDomainEvent.PuzzleComputationCompletedEvent(var coord, var ans, var count, var corrId) ->
                    "Observed answer computed for " + coord.formattedCode() + " using " + count + " patterns";
            case EnterpriseDomainEvent.AiSynergyAuditCompletedEvent(var coord, var rating, var corrId) ->
                    "Observed AI Synergy certification " + rating + " for " + coord.formattedCode();
        };

        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.OBSERVER,
                "EnterpriseDomainEventAuditObserver",
                detail
        );
    }
}
