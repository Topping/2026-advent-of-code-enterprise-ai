package com.enterprise.aoc.infrastructure;

import com.enterprise.aoc.application.PuzzleInputRepositoryPort;
import com.enterprise.aoc.domain.EnterpriseDomainEvent;
import com.enterprise.aoc.domain.ImmutablePuzzleLineValueObject;
import com.enterprise.aoc.domain.PuzzleInputAggregate;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.PuzzleDayCoordinate;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

/**
 * Hexagonal Secondary Adapter reading Advent of Code datasets from classpath resources
 * (compatible with GraalVM Native Image resource inclusion) or local filesystem paths.
 */
@ApplicationScoped
@TextbookDesignPattern(
        value = {DesignPatternType.HEXAGONAL_ADAPTER, DesignPatternType.REPOSITORY},
        textbookCitation = "Cockburn (2005) — Secondary Adapter; Evans (2003) — Repository"
)
public class ClasspathPuzzleInputRepositoryAdapter implements PuzzleInputRepositoryPort {

    private final Event<EnterpriseDomainEvent> domainEventBus;

    @Inject
    public ClasspathPuzzleInputRepositoryAdapter(Event<EnterpriseDomainEvent> domainEventBus) {
        this.domainEventBus = Objects.requireNonNull(domainEventBus, "domainEventBus must not be null");
    }

    @Override
    public PuzzleInputAggregate loadInputAggregate(
            PuzzleDayCoordinate coordinate,
            String resourcePath,
            String correlationId
    ) {
        Objects.requireNonNull(coordinate, "coordinate must not be null");
        Objects.requireNonNull(resourcePath, "resourcePath must not be null");
        Objects.requireNonNull(correlationId, "correlationId must not be null");

        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.REPOSITORY,
                "ClasspathPuzzleInputRepositoryAdapter",
                "Loading aggregate from resource: " + resourcePath
        );
        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.HEXAGONAL_ADAPTER,
                "ClasspathPuzzleInputRepositoryAdapter",
                "Adapted I/O source into PuzzleInputAggregate"
        );

        List<String> rawLines = readLines(resourcePath);
        List<ImmutablePuzzleLineValueObject> domainLines = rawLines.stream()
                .map(ImmutablePuzzleLineValueObject::new)
                .toList();

        PuzzleInputAggregate aggregate = new PuzzleInputAggregate(domainLines);
        domainEventBus.fire(new EnterpriseDomainEvent.PuzzleIngestionCompletedEvent(
                coordinate,
                aggregate.lineCount(),
                correlationId
        ));
        return aggregate;
    }

    private List<String> readLines(String resourcePath) {
        Path diskPath = Path.of(resourcePath);
        if (Files.isRegularFile(diskPath)) {
            try {
                return Files.readAllLines(diskPath, StandardCharsets.UTF_8);
            } catch (IOException ioException) {
                throw new IllegalStateException("Failed to read puzzle input file: " + resourcePath, ioException);
            }
        }

        String normalizedResource = resourcePath.startsWith("/") ? resourcePath.substring(1) : resourcePath;
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        if (classLoader == null) {
            classLoader = ClasspathPuzzleInputRepositoryAdapter.class.getClassLoader();
        }
        try (InputStream stream = classLoader.getResourceAsStream(normalizedResource)) {
            if (stream == null) {
                throw new IllegalArgumentException("Puzzle input resource not found on classpath or disk: " + resourcePath);
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                return reader.lines().toList();
            }
        } catch (IOException ioException) {
            throw new IllegalStateException("Failed to read classpath puzzle resource: " + resourcePath, ioException);
        }
    }
}
