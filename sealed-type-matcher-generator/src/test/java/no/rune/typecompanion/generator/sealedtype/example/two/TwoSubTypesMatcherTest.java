package no.rune.typecompanion.generator.sealedtype.example.two;

import no.rune.typecompanion.generator.sealedtype.SealedTypeMatcherGenerator;
import no.rune.typecompanion.generator.sealedtype.example.two.TwoSubTypes.TypeOne;
import no.rune.typecompanion.generator.sealedtype.example.two.TwoSubTypes.TypeTwo;
import org.junit.jupiter.api.Test;

import static no.rune.typecompanion.generator.JavaCompilationUnitMatcher.compiles;
import static no.rune.typecompanion.generator.JavaSourceFileReader.testSourcesReader;
import static no.rune.typecompanion.generator.sealedtype.example.two.TwoSubTypesMatcher.caseOfTypeOne;
import static no.rune.typecompanion.generator.sealedtype.example.two.TwoSubTypesMatcher.caseOfTypeTwo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.anything;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static uk.co.probablyfine.matchers.Java8Matchers.where;

class TwoSubTypesMatcherTest {

    @Test
    void matchesTheCase() {
        assertAll(
                () -> assertThat(new TypeOne("x", 42), caseOfTypeOne()),
                () -> assertThat(new TypeTwo("x", 42), caseOfTypeTwo()));
    }

    @Test
    void matchesBothCaseAndMatcher() {
        assertAll(
                () -> assertThat(new TypeOne("x", 42), caseOfTypeOne(where(TypeOne::number, is(42)))),
                () -> assertThat(new TypeTwo("x", 42), caseOfTypeTwo(where(TypeTwo::biggerNumber, is(42L)))));
    }

    @Test
    void unexpectedType() {
        assertThat(assertThrows(AssertionError.class,
                () -> assertThat(new TypeTwo("x", 42), caseOfTypeOne(not(anything())))),
                where(Throwable::getMessage, containsString("was a TypeTwo")));
    }

    @Test
    void correctTypeButNonMatching() {
        assertThat(
                assertThrows(AssertionError.class, () -> assertThat(new TypeTwo("x", 42),
                        caseOfTypeOne(not(anything())))), where(Throwable::getMessage, containsString("was a TypeTwo")));
    }


    @Test
    void generatesExpectedMatcher() {
        var generatedMatcher = new SealedTypeMatcherGenerator().generateFor(TwoSubTypes.class);
        assertEquals(testSourcesReader.readSourceOf(TwoSubTypesMatcher.class), generatedMatcher.content());
        assertThat(generatedMatcher, compiles());
    }
}
