package com.enterprise.aoc.spi;

import jakarta.enterprise.util.Nonbinding;
import jakarta.interceptor.InterceptorBinding;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * CDI Interceptor Binding activating Quarkus ArC build-time proxy telemetry
 * around textbook pattern execution.
 */
@Inherited
@InterceptorBinding
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface AuditPatternExecution {

    @Nonbinding
    DesignPatternType pattern() default DesignPatternType.CDI_INTERCEPTOR_ASPECT;

    @Nonbinding
    String detail() default "CDI Build-Time Aspect Invocation";
}
