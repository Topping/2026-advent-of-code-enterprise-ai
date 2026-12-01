package com.enterprise.aoc.day00;

import com.enterprise.aoc.patterns.EnterpriseVisitor;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * GoF Visitor evaluating sealed Day 00 AST nodes using Java 25 record-pattern switching.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.VISITOR,
        textbookCitation = "Gamma et al. (1994) — Visitor (p. 331)"
)
public class Day00CalibrationAstVisitor implements EnterpriseVisitor<Day00CalibrationNode, Long> {

    @Override
    public Long visit(Day00CalibrationNode element) {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.VISITOR,
                "Day00CalibrationAstVisitor",
                "Visiting calibration AST node via exhaustive sealed switch"
        );
        return switch (element) {
            case Day00CalibrationNode.StandardCalibrationSignalNode(var token) -> token.rawValue();
            case Day00CalibrationNode.AmplifiedCalibrationSignalNode(var token) ->
                    Math.multiplyExact(token.rawValue(), token.rawValue());
        };
    }
}
