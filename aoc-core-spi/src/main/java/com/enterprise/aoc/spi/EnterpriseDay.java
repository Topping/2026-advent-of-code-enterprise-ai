package com.enterprise.aoc.spi;

import jakarta.enterprise.util.AnnotationLiteral;
import jakarta.inject.Qualifier;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * CDI Qualifier identifying the exact Advent of Code Day and Part served by a solution bean.
 */
@Qualifier
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.PARAMETER, ElementType.METHOD})
public @interface EnterpriseDay {

    int day();

    int part();

    final class EnterpriseDayLiteral extends AnnotationLiteral<EnterpriseDay> implements EnterpriseDay {
        private final int day;
        private final int part;

        public EnterpriseDayLiteral(int day, int part) {
            this.day = day;
            this.part = part;
        }

        @Override
        public int day() {
            return day;
        }

        @Override
        public int part() {
            return part;
        }
    }
}
