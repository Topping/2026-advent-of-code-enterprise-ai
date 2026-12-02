package com.enterprise.aoc.runner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.quarkus.test.junit.main.Launch;
import io.quarkus.test.junit.main.LaunchResult;
import io.quarkus.test.junit.main.QuarkusMainTest;
import org.junit.jupiter.api.Test;

@QuarkusMainTest
class EnterpriseAocCliCommandTest {

    @Test
    @Launch({"--day=0", "--part=1"})
    void cliDeliversDay00Part1WithCdiInterceptorAudit(LaunchResult result) {
        assertEquals(0, result.exitCode());
        String output = result.getOutput();
        assertTrue(output.contains("VERIFIED ANSWER     : 100"), () -> "Unexpected output:\n" + output);
        assertTrue(output.contains("CDI_INTERCEPTOR_ASPECT"), () -> "Missing CDI interceptor audit:\n" + output);
        assertTrue(output.contains("SCOPED_VALUE_CONTEXT"), () -> "Missing JEP 506 ScopedValue audit:\n" + output);
    }

    @Test
    @Launch({"--day=0", "--part=2"})
    void cliDeliversDay00Part2(LaunchResult result) {
        assertEquals(0, result.exitCode());
        String output = result.getOutput();
        assertTrue(output.contains("VERIFIED ANSWER     : 3000"), () -> "Unexpected output:\n" + output);
    }

    @Test
    @Launch(value = {"--day=0", "--part=1", "--min-patterns=99"}, exitCode = 2)
    void cliRejectsInsufficientPatternQuota(LaunchResult result) {
        assertEquals(2, result.exitCode());
        assertTrue(result.getOutput().contains("ANTI-YAGNI PATTERN QUOTA VIOLATION"));
    }

    @Test
    @Launch({"--day=1", "--part=1"})
    void cliDeliversDay01Part1WithCdiInterceptorAudit(LaunchResult result) {
        assertEquals(0, result.exitCode());
        String output = result.getOutput();
        assertTrue(output.contains("VERIFIED ANSWER     : 186276"), () -> "Unexpected output:\n" + output);
        assertTrue(output.contains("CDI_INTERCEPTOR_ASPECT"), () -> "Missing CDI interceptor audit:\n" + output);
        assertTrue(output.contains("SCOPED_VALUE_CONTEXT"), () -> "Missing JEP 506 ScopedValue audit:\n" + output);
    }

    @Test
    @Launch({"--day=1", "--part=2"})
    void cliDeliversDay01Part2WithCdiInterceptorAudit(LaunchResult result) {
        assertEquals(0, result.exitCode());
        String output = result.getOutput();
        assertTrue(output.contains("VERIFIED ANSWER     : 193050"), () -> "Unexpected output:\n" + output);
        assertTrue(output.contains("CDI_INTERCEPTOR_ASPECT"), () -> "Missing CDI interceptor audit:\n" + output);
        assertTrue(output.contains("SCOPED_VALUE_CONTEXT"), () -> "Missing JEP 506 ScopedValue audit:\n" + output);
    }

    @Test
    @Launch({"--day=2", "--part=1"})
    void cliDeliversDay02Part1WithCdiInterceptorAudit(LaunchResult result) {
        assertEquals(0, result.exitCode());
        String output = result.getOutput();
        assertTrue(output.contains("VERIFIED ANSWER     : 16"), () -> "Unexpected output:\n" + output);
        assertTrue(output.contains("CDI_INTERCEPTOR_ASPECT"), () -> "Missing CDI interceptor audit:\n" + output);
        assertTrue(output.contains("SCOPED_VALUE_CONTEXT"), () -> "Missing JEP 506 ScopedValue audit:\n" + output);
    }
}
