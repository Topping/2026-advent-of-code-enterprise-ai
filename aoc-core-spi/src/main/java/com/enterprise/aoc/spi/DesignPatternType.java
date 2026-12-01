package com.enterprise.aoc.spi;

/**
 * Canonical Enterprise Pattern Taxonomy combining all 23 Gang of Four (GoF) patterns
 * with mandatory Modern Java 25 and Quarkus Enterprise Architecture capabilities.
 */
public enum DesignPatternType {
    // Creational (GoF)
    ABSTRACT_FACTORY,
    BUILDER,
    FACTORY_METHOD,
    PROTOTYPE,
    SINGLETON,

    // Structural (GoF)
    ADAPTER,
    BRIDGE,
    COMPOSITE,
    DECORATOR,
    FACADE,
    FLYWEIGHT,
    PROXY,

    // Behavioral (GoF)
    CHAIN_OF_RESPONSIBILITY,
    COMMAND,
    INTERPRETER,
    ITERATOR,
    MEDIATOR,
    MEMENTO,
    OBSERVER,
    STATE,
    STRATEGY,
    TEMPLATE_METHOD,
    VISITOR,

    // Enterprise & Modern Java 25 Extensions
    CQRS_COMMAND,
    SPECIFICATION,
    REPOSITORY,
    HEXAGONAL_PORT,
    HEXAGONAL_ADAPTER,
    STREAM_GATHERER,
    SCOPED_VALUE_CONTEXT,
    SEALED_ADT_OUTCOME,
    VIRTUAL_THREAD_EXECUTOR,
    CDI_INTERCEPTOR_ASPECT,
    FLEXIBLE_CONSTRUCTOR_GUARD
}
