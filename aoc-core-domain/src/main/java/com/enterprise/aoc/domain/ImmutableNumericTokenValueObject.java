package com.enterprise.aoc.domain;

import java.util.Objects;

/**
 * Strongly typed immutable Value Object wrapping a parsed numeric token so naked primitives
 * never traverse enterprise domain boundaries unguarded.
 */
public final class ImmutableNumericTokenValueObject extends AbstractEnterpriseValueObject<Long> {

    public ImmutableNumericTokenValueObject(Long rawValue) {
        Objects.requireNonNull(rawValue, "Numeric token rawValue must not be null");
        super(rawValue);
    }

    public static ImmutableNumericTokenValueObject parse(String lexicalToken) {
        Objects.requireNonNull(lexicalToken, "lexicalToken must not be null");
        return new ImmutableNumericTokenValueObject(Long.parseLong(lexicalToken.trim()));
    }
}
