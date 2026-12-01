package com.enterprise.aoc.spi;

/**
 * Java 25 Scoped Value (JEP 506) carrier propagating the active PatternExecutionAuditSession
 * across virtual threads without mutable ThreadLocal leaks.
 */
@TextbookDesignPattern(
        value = DesignPatternType.SCOPED_VALUE_CONTEXT,
        textbookCitation = "OpenJDK JEP 506 (Java 25 Scoped Values)",
        antiYagniJustification = "Virtual-thread-safe distributed audit context for single-process CLI puzzles"
)
public final class EnterpriseTelemetryContext {

    public static final ScopedValue<PatternExecutionAuditSession> CURRENT_SESSION = ScopedValue.newInstance();

    private EnterpriseTelemetryContext() {
    }

    public static void recordIfBound(DesignPatternType pattern, String componentName, String detail) {
        if (CURRENT_SESSION.isBound()) {
            CURRENT_SESSION.get().recordInvocation(pattern, componentName, detail);
        }
    }
}
