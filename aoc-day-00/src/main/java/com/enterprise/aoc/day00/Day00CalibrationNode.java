package com.enterprise.aoc.day00;

import com.enterprise.aoc.domain.ImmutableNumericTokenValueObject;
import com.enterprise.aoc.patterns.EnterpriseVisitable;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Objects;

/**
 * Sealed AST node hierarchy representing Day 00 North Pole calibration signals.
 */
@TextbookDesignPattern(
        value = {DesignPatternType.VISITOR, DesignPatternType.SEALED_ADT_OUTCOME},
        textbookCitation = "Gamma et al. (1994) — Visitor; Java Sealed Types"
)
public sealed interface Day00CalibrationNode
        extends EnterpriseVisitable<Day00CalibrationNode>
        permits Day00CalibrationNode.StandardCalibrationSignalNode,
                Day00CalibrationNode.AmplifiedCalibrationSignalNode {

    ImmutableNumericTokenValueObject token();

    record StandardCalibrationSignalNode(ImmutableNumericTokenValueObject token) implements Day00CalibrationNode {
        public StandardCalibrationSignalNode {
            Objects.requireNonNull(token, "token must not be null");
        }
    }

    record AmplifiedCalibrationSignalNode(ImmutableNumericTokenValueObject token) implements Day00CalibrationNode {
        public AmplifiedCalibrationSignalNode {
            Objects.requireNonNull(token, "token must not be null");
        }
    }
}
