package com.enterprise.aoc.domain;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Objects;

/**
 * Base Domain Value Object enforcing Java 25 Flexible Constructor Bodies (JEP 513)
 * invariant validation prior to super() invocation.
 */
@TextbookDesignPattern(
        value = DesignPatternType.FLEXIBLE_CONSTRUCTOR_GUARD,
        textbookCitation = "OpenJDK JEP 513 — Flexible Constructor Bodies; Evans (2003) Value Object"
)
public abstract class AbstractEnterpriseValueObject<T> {

    private final T rawValue;

    protected AbstractEnterpriseValueObject(T rawValue) {
        Objects.requireNonNull(rawValue, "Enterprise value object rawValue must not be null");
        this.rawValue = rawValue;
        super();
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.FLEXIBLE_CONSTRUCTOR_GUARD,
                getClass().getSimpleName(),
                "Validated value object invariant in JEP 513 constructor prologue"
        );
    }

    public final T rawValue() {
        return rawValue;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        AbstractEnterpriseValueObject<?> that = (AbstractEnterpriseValueObject<?>) other;
        return Objects.equals(rawValue, that.rawValue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), rawValue);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[" + rawValue + "]";
    }
}
