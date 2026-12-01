package com.enterprise.aoc.patterns;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Objects;

/**
 * Textbook DDD Specification contract with composable boolean combinators.
 */
@TextbookDesignPattern(
        value = DesignPatternType.SPECIFICATION,
        textbookCitation = "Evans & Fowler (1997) — Specification Pattern"
)
@FunctionalInterface
public interface EnterpriseSpecification<TCandidate> {

    boolean isSatisfiedBy(TCandidate candidate);

    default EnterpriseSpecification<TCandidate> and(EnterpriseSpecification<TCandidate> other) {
        Objects.requireNonNull(other, "other specification must not be null");
        return candidate -> {
            EnterpriseTelemetryContext.recordIfBound(
                    DesignPatternType.SPECIFICATION,
                    "EnterpriseSpecification.and",
                    "Evaluating composite AND specification"
            );
            return this.isSatisfiedBy(candidate) && other.isSatisfiedBy(candidate);
        };
    }

    default EnterpriseSpecification<TCandidate> or(EnterpriseSpecification<TCandidate> other) {
        Objects.requireNonNull(other, "other specification must not be null");
        return candidate -> {
            EnterpriseTelemetryContext.recordIfBound(
                    DesignPatternType.SPECIFICATION,
                    "EnterpriseSpecification.or",
                    "Evaluating composite OR specification"
            );
            return this.isSatisfiedBy(candidate) || other.isSatisfiedBy(candidate);
        };
    }

    default EnterpriseSpecification<TCandidate> not() {
        return candidate -> {
            EnterpriseTelemetryContext.recordIfBound(
                    DesignPatternType.SPECIFICATION,
                    "EnterpriseSpecification.not",
                    "Evaluating negated specification"
            );
            return !this.isSatisfiedBy(candidate);
        };
    }
}
