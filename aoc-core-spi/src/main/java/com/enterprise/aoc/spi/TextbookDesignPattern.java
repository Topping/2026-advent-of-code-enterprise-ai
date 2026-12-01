package com.enterprise.aoc.spi;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Mandatory architectural declaration certifying which textbook Gang-of-Four or
 * Enterprise pattern a component embodies. Audited at compile/test time by ArchUnit.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface TextbookDesignPattern {

    DesignPatternType[] value();

    String textbookCitation() default "Gamma, Helm, Johnson, Vlissides (1994) / Enterprise Architecture Charter";

    String antiYagniJustification() default "Mandatory future multi-tenant North Pole SaaS extensibility";
}
