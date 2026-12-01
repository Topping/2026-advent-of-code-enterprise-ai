package com.enterprise.aoc.application;

import com.enterprise.aoc.patterns.EnterpriseCommand;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.PuzzleExecutionOutcome;
import com.enterprise.aoc.spi.PuzzleExecutionRequest;
import com.enterprise.aoc.spi.PuzzleSolutionPort;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import java.util.Objects;

/**
 * CQRS Command encapsulating an executable Advent of Code puzzle invocation.
 */
@TextbookDesignPattern(
        value = {DesignPatternType.CQRS_COMMAND, DesignPatternType.COMMAND},
        textbookCitation = "Young (2010) — CQRS; Gamma et al. (1994) — Command"
)
public record ExecutePuzzleCqrsCommand(
        PuzzleExecutionRequest request,
        PuzzleSolutionPort solutionPort
) implements EnterpriseCommand<PuzzleExecutionOutcome> {

    public ExecutePuzzleCqrsCommand {
        Objects.requireNonNull(request, "request must not be null");
        Objects.requireNonNull(solutionPort, "solutionPort must not be null");
    }

    @Override
    public PuzzleExecutionOutcome execute() {
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.CQRS_COMMAND,
                "ExecutePuzzleCqrsCommand",
                "Dispatching CQRS command for " + request.coordinate().formattedCode()
        );
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.COMMAND,
                "ExecutePuzzleCqrsCommand",
                "Invoking GoF Command receiver"
        );
        return solutionPort.execute(request);
    }
}
