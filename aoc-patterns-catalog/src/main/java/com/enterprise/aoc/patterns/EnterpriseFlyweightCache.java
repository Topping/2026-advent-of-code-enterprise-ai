package com.enterprise.aoc.patterns;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/**
 * Textbook GoF Flyweight Cache sharing immutable value objects across high-volume puzzle runs.
 */
@TextbookDesignPattern(
        value = DesignPatternType.FLYWEIGHT,
        textbookCitation = "Gamma et al. (1994) — Flyweight (p. 195)"
)
public abstract class EnterpriseFlyweightCache<TKey, TValue> {

    private final Map<TKey, TValue> intrinsicPool = new ConcurrentHashMap<>();

    public TValue acquire(TKey key, Function<TKey, TValue> creator) {
        Objects.requireNonNull(key, "flyweight key must not be null");
        Objects.requireNonNull(creator, "flyweight creator must not be null");
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.FLYWEIGHT,
                getClass().getSimpleName(),
                "Acquiring flyweight instance for key"
        );
        return intrinsicPool.computeIfAbsent(key, creator);
    }

    public int poolSize() {
        return intrinsicPool.size();
    }
}
