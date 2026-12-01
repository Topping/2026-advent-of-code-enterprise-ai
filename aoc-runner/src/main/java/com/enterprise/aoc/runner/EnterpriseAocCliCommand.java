package com.enterprise.aoc.runner;

import com.enterprise.aoc.application.EnterprisePuzzleDeliveryFacade;
import com.enterprise.aoc.spi.PuzzleDayCoordinate;
import com.enterprise.aoc.spi.PuzzleExecutionOutcome;
import com.enterprise.aoc.spi.PuzzleExecutionRequest;
import io.quarkus.picocli.runtime.annotations.TopCommand;
import jakarta.inject.Inject;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

/**
 * Quarkus Picocli TopCommand orchestrating Enterprise Advent of Code delivery from JVM or GraalVM Native Image.
 */
@TopCommand
@Command(
        name = "aoc-enterprise",
        mixinStandardHelpOptions = true,
        version = "2026.1.0-ENTERPRISE",
        description = "2026 Advent of Code Enterprise AI — Supersonic Subatomic Over-Engineering CLI"
)
public class EnterpriseAocCliCommand implements Callable<Integer> {

    private final EnterprisePuzzleDeliveryFacade deliveryFacade;

    @Option(names = {"-d", "--day"}, defaultValue = "0", description = "Advent of Code day (0-25)")
    int day;

    @Option(names = {"-p", "--part"}, defaultValue = "1", description = "Puzzle part (1 or 2)")
    int part;

    @Option(names = {"-i", "--input"}, description = "Classpath resource or disk file path for puzzle input")
    String inputPath;

    @Option(names = {"--min-patterns"}, defaultValue = "8", description = "Minimum distinct runtime design patterns required")
    int minimumPatternQuota;

    @Option(names = {"--strict-compliance"}, defaultValue = "true", negatable = true,
            description = "Fail execution if runtime pattern quota is not met")
    boolean strictComplianceMode;

    @Inject
    public EnterpriseAocCliCommand(EnterprisePuzzleDeliveryFacade deliveryFacade) {
        this.deliveryFacade = Objects.requireNonNull(deliveryFacade, "deliveryFacade must not be null");
    }

    @Override
    public Integer call() {
        String resolvedInputPath = (inputPath == null || inputPath.isBlank())
                ? String.format("inputs/examples/day-%02d.txt", day)
                : inputPath;

        var coordinate = new PuzzleDayCoordinate(2026, day, part);
        var correlationId = "CORR-" + coordinate.formattedCode() + "-" + UUID.randomUUID().toString().substring(0, 8);
        var request = new PuzzleExecutionRequest(
                coordinate,
                resolvedInputPath,
                correlationId,
                strictComplianceMode,
                minimumPatternQuota
        );

        PuzzleExecutionOutcome outcome = deliveryFacade.deliverSolution(request);
        System.out.println(deliveryFacade.formatExecutiveReport(outcome));

        return switch (outcome) {
            case PuzzleExecutionOutcome.VerifiedPuzzleAnswer _ -> 0;
            case PuzzleExecutionOutcome.ComplianceAuditFailure _ -> 2;
            case PuzzleExecutionOutcome.GovernanceViolationOutcome _ -> 1;
        };
    }
}
