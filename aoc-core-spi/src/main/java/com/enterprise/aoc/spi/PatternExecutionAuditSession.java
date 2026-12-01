package com.enterprise.aoc.spi;

import java.time.Instant;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Thread-safe audit session collecting runtime proof that mandated textbook design patterns
 * actually executed during puzzle computation (no dead boilerplate allowed).
 */
public final class PatternExecutionAuditSession {

    private final String correlationId;
    private final Set<DesignPatternType> executedPatterns = ConcurrentHashMap.newKeySet();
    private final List<PatternInvocationEvent> timeline = new CopyOnWriteArrayList<>();

    public PatternExecutionAuditSession(String correlationId) {
        this.correlationId = Objects.requireNonNull(correlationId, "correlationId must not be null");
    }

    public void recordInvocation(DesignPatternType pattern, String componentName, String detail) {
        Objects.requireNonNull(pattern, "pattern must not be null");
        executedPatterns.add(pattern);
        timeline.add(new PatternInvocationEvent(
                Instant.now(),
                pattern,
                componentName == null ? "UnknownComponent" : componentName,
                detail == null ? "" : detail,
                Thread.currentThread().toString()
        ));
    }

    public Set<DesignPatternType> distinctPatternsExecuted() {
        if (executedPatterns.isEmpty()) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(EnumSet.copyOf(executedPatterns));
    }

    public List<PatternInvocationEvent> invocationTimeline() {
        return List.copyOf(timeline);
    }

    public boolean meetsQuota(int minimumDistinctPatterns) {
        return executedPatterns.size() >= minimumDistinctPatterns;
    }

    public String correlationId() {
        return correlationId;
    }
}
