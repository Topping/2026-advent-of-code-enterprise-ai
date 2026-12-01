package com.enterprise.aoc.infrastructure;

import com.enterprise.aoc.application.PuzzleSolutionDecoratorPort;
import com.enterprise.aoc.domain.EnterpriseDomainEvent;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.PuzzleSolutionPort;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import java.util.Objects;

/**
 * Hexagonal Adapter & Factory Method constructing the AI Synergy Telemetry Decorator.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = {DesignPatternType.HEXAGONAL_ADAPTER, DesignPatternType.FACTORY_METHOD},
        textbookCitation = "Cockburn (2005); Gamma et al. (1994) — Factory Method"
)
public class EnterpriseAiSynergyDecoratorAdapter implements PuzzleSolutionDecoratorPort {

    private final Event<EnterpriseDomainEvent> domainEventBus;

    @Inject
    public EnterpriseAiSynergyDecoratorAdapter(Event<EnterpriseDomainEvent> domainEventBus) {
        this.domainEventBus = Objects.requireNonNull(domainEventBus, "domainEventBus must not be null");
    }

    @Override
    public PuzzleSolutionPort decorate(PuzzleSolutionPort target) {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.HEXAGONAL_ADAPTER,
                "EnterpriseAiSynergyDecoratorAdapter",
                "Adapted PuzzleSolutionPort into AI Synergy Decorator"
        );
        return new EnterpriseAiSynergyTelemetryDecorator(target, domainEventBus);
    }
}
