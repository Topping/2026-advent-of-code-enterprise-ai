package com.enterprise.aoc.day01;

import com.enterprise.aoc.patterns.EnterpriseVisitor;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * GoF Visitor evaluating sealed Day 01 container manifest AST nodes using Java 25 record-pattern switch.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = DesignPatternType.VISITOR,
        textbookCitation = "Gamma et al. (1994) — Visitor (p. 331)"
)
public class Day01ManifestAstVisitor implements EnterpriseVisitor<Day01ContainerManifestNode, Long> {

    @Override
    public Long visit(Day01ContainerManifestNode element) {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.VISITOR,
                "Day01ManifestAstVisitor",
                "Evaluating Day 01 container manifest AST node via exhaustive sealed switch"
        );
        return switch (element) {
            case Day01ContainerManifestNode.ContainerFrequencyEntryNode(var containerId, var _) ->
                    containerId.rawValue();
            case Day01ContainerManifestNode.ContainerRankedSelectionNode(var containerId, var _, var _) ->
                    containerId.rawValue();
        };
    }
}
