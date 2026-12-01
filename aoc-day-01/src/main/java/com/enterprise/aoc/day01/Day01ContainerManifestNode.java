package com.enterprise.aoc.day01;

import com.enterprise.aoc.patterns.EnterpriseVisitable;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Objects;

/**
 * Sealed AST node hierarchy representing Day 01 Dusty Shed container manifest frequency structures.
 */
@TextbookDesignPattern(
        value = {DesignPatternType.VISITOR, DesignPatternType.SEALED_ADT_OUTCOME},
        textbookCitation = "Gamma et al. (1994) — Visitor; Java 25 Sealed Interfaces & Record Patterns"
)
public sealed interface Day01ContainerManifestNode
        extends EnterpriseVisitable<Day01ContainerManifestNode>
        permits Day01ContainerManifestNode.ContainerFrequencyEntryNode,
                Day01ContainerManifestNode.ContainerRankedSelectionNode {

    Day01ContainerIdValueObject containerId();

    long frequency();

    record ContainerFrequencyEntryNode(
            Day01ContainerIdValueObject containerId,
            long frequency
    ) implements Day01ContainerManifestNode {
        public ContainerFrequencyEntryNode {
            Objects.requireNonNull(containerId, "containerId must not be null");
            if (frequency <= 0L) {
                throw new IllegalArgumentException("Container frequency must be positive, got: " + frequency);
            }
        }
    }

    record ContainerRankedSelectionNode(
            Day01ContainerIdValueObject containerId,
            long frequency,
            int rank
    ) implements Day01ContainerManifestNode {
        public ContainerRankedSelectionNode {
            Objects.requireNonNull(containerId, "containerId must not be null");
            if (frequency <= 0L) {
                throw new IllegalArgumentException("Container frequency must be positive, got: " + frequency);
            }
            if (rank <= 0) {
                throw new IllegalArgumentException("Container rank must be positive, got: " + rank);
            }
        }
    }
}
