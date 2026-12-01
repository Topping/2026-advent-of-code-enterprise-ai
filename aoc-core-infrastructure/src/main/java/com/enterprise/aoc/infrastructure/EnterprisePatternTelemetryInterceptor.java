package com.enterprise.aoc.infrastructure;

import com.enterprise.aoc.spi.AuditPatternExecution;
import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.EnterpriseTelemetryContext;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

/**
 * Quarkus ArC Build-Time CDI Interceptor auditing annotated puzzle executions without reflection.
 */
@AuditPatternExecution
@Interceptor
@Priority(Interceptor.Priority.APPLICATION)
@TextbookDesignPattern(
        value = DesignPatternType.CDI_INTERCEPTOR_ASPECT,
        textbookCitation = "Jakarta Interceptors / Quarkus ArC Build-Time AOP"
)
public class EnterprisePatternTelemetryInterceptor {

    @AroundInvoke
    public Object auditPatternInvocation(InvocationContext context) throws Exception {
        AuditPatternExecution annotation = resolveBinding(context);
        String targetName = context.getMethod().getDeclaringClass().getSimpleName()
                + "#" + context.getMethod().getName();

        EnterpriseTelemetryContext.recordIfBound(
                DesignPatternType.CDI_INTERCEPTOR_ASPECT,
                targetName,
                "Quarkus ArC interceptor verified execution"
        );
        if (annotation != null && annotation.pattern() != DesignPatternType.CDI_INTERCEPTOR_ASPECT) {
            EnterpriseTelemetryContext.recordIfBound(
                    annotation.pattern(),
                    targetName,
                    annotation.detail()
            );
        }
        return context.proceed();
    }

    private AuditPatternExecution resolveBinding(InvocationContext context) {
        AuditPatternExecution methodLevel = context.getMethod().getAnnotation(AuditPatternExecution.class);
        if (methodLevel != null) {
            return methodLevel;
        }
        AuditPatternExecution declaringClassLevel =
                context.getMethod().getDeclaringClass().getAnnotation(AuditPatternExecution.class);
        if (declaringClassLevel != null) {
            return declaringClassLevel;
        }
        Object target = context.getTarget();
        return target == null ? null : target.getClass().getAnnotation(AuditPatternExecution.class);
    }
}
