package com.enterprise.aoc.compliance;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.GeneralCodingRules.ACCESS_STANDARD_STREAMS;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.enterprise.aoc.spi.DesignPatternType;
import com.enterprise.aoc.spi.TextbookDesignPattern;
import com.tngtech.archunit.base.DescribedPredicate;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchCondition;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.ConditionEvents;
import com.tngtech.archunit.lang.SimpleConditionEvent;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Weaponized ArchUnit Fitness Functions enforcing the Anti-YAGNI Enterprise Charter.
 * The Gradle build intentionally FAILS if any Advent of Code solution is too simple.
 */
@AnalyzeClasses(packages = "com.enterprise.aoc", importOptions = ImportOption.DoNotIncludeTests.class)
class AntiYagniArchitectureComplianceTest {

    private static final Pattern DAY_PACKAGE_PATTERN =
            Pattern.compile("^(com\\.enterprise\\.aoc\\.day\\d{2})(?:\\..*)?$");

    private static final Pattern FORBIDDEN_SIMPLICITY_PATTERN =
            Pattern.compile(".*(Util|Utils|Helper|Simple|Quick|Hack).*");

    private static final List<String> APPROVED_ENTERPRISE_SUFFIXES = List.of(
            "Solver",
            "Factory",
            "Provider",
            "Builder",
            "Strategy",
            "Specification",
            "Visitor",
            "Node",
            "Decorator",
            "Proxy",
            "Adapter",
            "Repository",
            "Mediator",
            "Facade",
            "Command",
            "Handler",
            "Context",
            "Cache",
            "ValueObject",
            "Event",
            "Port",
            "Aggregator",
            "Orchestrator",
            "Gatherer"
    );

    @ArchTest
    static final ArchRule noSimplicityOrHelperClassesAllowed = classes()
            .should(notHaveForbiddenSimplicityName())
            .because("YAGNI is strictly prohibited: replace helpers/utils with formal Factories, Visitors, or Specifications.");

    @ArchTest
    static final ArchRule dayModulesMustUseApprovedEnterpriseSuffixes = classes()
            .that(resideInAnyDayModule())
            .and()
            .areTopLevelClasses()
            .should(haveAnApprovedEnterpriseSuffix())
            .because("Every top-level type in a daily vertical slice must carry an approved Enterprise Pattern suffix.");

    @ArchTest
    static final ArchRule spiMustRemainPure = noClasses()
            .that()
            .resideInAPackage("..spi..")
            .should()
            .dependOnClassesThat(
                    JavaClass.Predicates.resideInAnyPackage(
                            "..patterns..", "..domain..", "..application..", "..infrastructure..", "..runner.."
                    ).or(resideInAnyDayModule())
            )
            .because("aoc-core-spi is the innermost contract ring of the Hexagonal Architecture.");

    @ArchTest
    static final ArchRule patternsCatalogMustNotDependOnOuterRings = noClasses()
            .that()
            .resideInAPackage("..patterns..")
            .should()
            .dependOnClassesThat(
                    JavaClass.Predicates.resideInAnyPackage(
                            "..domain..", "..application..", "..infrastructure..", "..runner.."
                    ).or(resideInAnyDayModule())
            )
            .because("aoc-patterns-catalog must depend only on aoc-core-spi.");

    @ArchTest
    static final ArchRule domainMustNotDependOnApplicationOrInfrastructure = noClasses()
            .that()
            .resideInAPackage("..domain..")
            .should()
            .dependOnClassesThat(
                    JavaClass.Predicates.resideInAnyPackage(
                            "..application..", "..infrastructure..", "..runner.."
                    ).or(resideInAnyDayModule())
            )
            .because("Hexagonal Domain entities and value objects cannot depend on application or infrastructure.");

    @ArchTest
    static final ArchRule applicationMustNotDependOnInfrastructureOrRunner = noClasses()
            .that()
            .resideInAPackage("..application..")
            .should()
            .dependOnClassesThat(
                    JavaClass.Predicates.resideInAnyPackage(
                            "..infrastructure..", "..runner.."
                    ).or(resideInAnyDayModule())
            )
            .because("Hexagonal Application orchestration must communicate with infrastructure solely via Ports.");

    @ArchTest
    static final ArchRule noStandardStreamsOutsideRunner = noClasses()
            .that()
            .resideOutsideOfPackage("..runner..")
            .should(ACCESS_STANDARD_STREAMS)
            .because("Business and domain layers must emit outputs exclusively through EnterpriseExecutiveReportPort.");

    @ArchTest
    void everyDayPackageMustMeetMandatoryPatternQuota(JavaClasses importedClasses) {
        Map<String, List<JavaClass>> classesByDay = new HashMap<>();

        for (JavaClass javaClass : importedClasses) {
            Matcher matcher = DAY_PACKAGE_PATTERN.matcher(javaClass.getPackageName());
            if (matcher.matches()) {
                String dayBasePackage = matcher.group(1);
                classesByDay.computeIfAbsent(dayBasePackage, _ -> new java.util.ArrayList<>()).add(javaClass);
            }
        }

        assertFalse(classesByDay.isEmpty(), "Expected at least one com.enterprise.aoc.dayXX package (e.g., day00)");

        for (Map.Entry<String, List<JavaClass>> entry : classesByDay.entrySet()) {
            String dayPackage = entry.getKey();
            List<JavaClass> dayClasses = entry.getValue();

            int annotatedCount = 0;
            Set<DesignPatternType> distinctPatterns = EnumSet.noneOf(DesignPatternType.class);

            for (JavaClass dayClass : dayClasses) {
                if (dayClass.isAnnotatedWith(TextbookDesignPattern.class)) {
                    annotatedCount++;
                    TextbookDesignPattern annotation = dayClass.getAnnotationOfType(TextbookDesignPattern.class);
                    distinctPatterns.addAll(Arrays.asList(annotation.value()));
                }
            }

            assertTrue(
                    annotatedCount >= 6,
                    dayPackage + " violates Anti-YAGNI minimum class quota: expected >= 6 @TextbookDesignPattern classes, found " + annotatedCount
            );
            assertTrue(
                    distinctPatterns.size() >= 6,
                    dayPackage + " violates Anti-YAGNI pattern diversity quota: expected >= 6 distinct patterns, found " + distinctPatterns
            );
        }
    }

    private static DescribedPredicate<JavaClass> resideInAnyDayModule() {
        return new DescribedPredicate<>("reside in a com.enterprise.aoc.dayXX package") {
            @Override
            public boolean test(JavaClass javaClass) {
                return DAY_PACKAGE_PATTERN.matcher(javaClass.getPackageName()).matches();
            }
        };
    }

    private static ArchCondition<JavaClass> haveAnApprovedEnterpriseSuffix() {
        return new ArchCondition<>("have a class name ending with an approved Enterprise suffix") {
            @Override
            public void check(JavaClass javaClass, ConditionEvents events) {
                String simpleName = javaClass.getSimpleName();
                boolean approved = APPROVED_ENTERPRISE_SUFFIXES.stream().anyMatch(simpleName::endsWith);
                if (!approved) {
                    events.add(SimpleConditionEvent.violated(
                            javaClass,
                            simpleName + " in " + javaClass.getPackageName()
                                    + " lacks an approved Enterprise suffix: " + APPROVED_ENTERPRISE_SUFFIXES
                    ));
                }
            }
        };
    }

    private static ArchCondition<JavaClass> notHaveForbiddenSimplicityName() {
        return new ArchCondition<>("not have a forbidden simplicity/helper/util class name") {
            @Override
            public void check(JavaClass javaClass, ConditionEvents events) {
                String simpleName = javaClass.getSimpleName();
                if (FORBIDDEN_SIMPLICITY_PATTERN.matcher(simpleName).matches()) {
                    events.add(SimpleConditionEvent.violated(
                            javaClass,
                            simpleName + " in " + javaClass.getPackageName()
                                    + " violates Anti-YAGNI naming policy (no Util/Helper/Simple/Quick/Hack classes allowed)"
                    ));
                }
            }
        };
    }
}
