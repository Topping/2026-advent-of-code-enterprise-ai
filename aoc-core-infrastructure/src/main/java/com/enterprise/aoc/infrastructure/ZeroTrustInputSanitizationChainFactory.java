package com.enterprise.aoc.infrastructure;

import com.enterprise.aoc.domain.ImmutablePuzzleLineValueObject;
import com.enterprise.aoc.domain.PuzzleInputAggregate;
import com.enterprise.aoc.patterns.AbstractEnterpriseChainHandler;
import com.enterprise.aoc.patterns.EnterpriseChainHandler;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

/**
 * Factory Method building the mandatory Zero-Trust Input Sanitization Chain of Responsibility.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = {DesignPatternType.FACTORY_METHOD, DesignPatternType.CHAIN_OF_RESPONSIBILITY},
        textbookCitation = "Gamma et al. (1994) — Factory Method (p. 107) & Chain of Responsibility (p. 223)"
)
public class ZeroTrustInputSanitizationChainFactory {

    public EnterpriseChainHandler<PuzzleInputAggregate> createSanitizationChain() {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.FACTORY_METHOD,
                "ZeroTrustInputSanitizationChainFactory",
                "Constructed 3-stage Zero-Trust input sanitization chain"
        );

        var nonEmptyGuard = new NonEmptyAggregateGuardHandler();
        var controlCharScrubber = new ControlCharacterSanitizationHandler();
        var whitespaceNormalizer = new WhitespaceNormalizationHandler();

        nonEmptyGuard.linkNext(controlCharScrubber);
        controlCharScrubber.linkNext(whitespaceNormalizer);
        return nonEmptyGuard;
    }

    private static final class NonEmptyAggregateGuardHandler
            extends AbstractEnterpriseChainHandler<PuzzleInputAggregate> {

        private NonEmptyAggregateGuardHandler() {
            super("NonEmptyAggregateGuardHandler");
        }

        @Override
        protected PuzzleInputAggregate processCurrentLink(PuzzleInputAggregate context) {
            if (context.isEmpty()) {
                throw new IllegalArgumentException("Zero-Trust Violation: puzzle input aggregate is empty");
            }
            return context;
        }
    }

    private static final class ControlCharacterSanitizationHandler
            extends AbstractEnterpriseChainHandler<PuzzleInputAggregate> {

        private ControlCharacterSanitizationHandler() {
            super("ControlCharacterSanitizationHandler");
        }

        @Override
        protected PuzzleInputAggregate processCurrentLink(PuzzleInputAggregate context) {
            List<ImmutablePuzzleLineValueObject> scrubbed = context.stream()
                    .map(line -> new ImmutablePuzzleLineValueObject(
                            line.rawValue().replace("\r", "").replace("\0", "")
                    ))
                    .toList();
            return new PuzzleInputAggregate(scrubbed);
        }
    }

    private static final class WhitespaceNormalizationHandler
            extends AbstractEnterpriseChainHandler<PuzzleInputAggregate> {

        private WhitespaceNormalizationHandler() {
            super("WhitespaceNormalizationHandler");
        }

        @Override
        protected PuzzleInputAggregate processCurrentLink(PuzzleInputAggregate context) {
            List<ImmutablePuzzleLineValueObject> normalized = context.stream()
                    .map(ImmutablePuzzleLineValueObject::trimmed)
                    .toList();
            return new PuzzleInputAggregate(normalized);
        }
    }
}
