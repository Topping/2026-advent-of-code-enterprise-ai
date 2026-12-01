package com.enterprise.aoc.patterns;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Objects;

/**
 * Base Chain of Responsibility link demonstrating Java 25 Flexible Constructor Bodies (JEP 513)
 * by validating and initializing handler identity prior to invoking super().
 */
@TextbookDesignPattern(
        value = {DesignPatternType.CHAIN_OF_RESPONSIBILITY, DesignPatternType.FLEXIBLE_CONSTRUCTOR_GUARD},
        textbookCitation = "Gamma et al. (1994) — Chain of Responsibility; OpenJDK JEP 513"
)
public abstract class AbstractEnterpriseChainHandler<TContext> implements EnterpriseChainHandler<TContext> {

    private final String handlerName;
    private EnterpriseChainHandler<TContext> nextHandler;

    protected AbstractEnterpriseChainHandler(String handlerName) {
        if (handlerName == null || handlerName.isBlank()) {
            throw new IllegalArgumentException("Chain handlerName must not be blank");
        }
        this.handlerName = handlerName;
        super();
    }

    @Override
    public final void linkNext(EnterpriseChainHandler<TContext> next) {
        this.nextHandler = Objects.requireNonNull(next, "next handler must not be null");
    }

    @Override
    public final TContext handle(TContext context) {
        Objects.requireNonNull(context, "chain context must not be null");
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.CHAIN_OF_RESPONSIBILITY,
                handlerName,
                "Processing Zero-Trust chain link: " + handlerName
        );
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.FLEXIBLE_CONSTRUCTOR_GUARD,
                handlerName,
                "Verified JEP 513 pre-super() initialized handler identity"
        );
        TContext processed = processCurrentLink(context);
        if (nextHandler != null) {
            return nextHandler.handle(processed);
        }
        return processed;
    }

    protected String handlerName() {
        return handlerName;
    }

    protected abstract TContext processCurrentLink(TContext context);
}
