package no.rune.typecompanion.generator.sealedtype.example.two;

import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeDiagnosingMatcher;

public final class TwoSubTypesMatcher<CASE extends TwoSubTypes> extends TypeSafeDiagnosingMatcher<TwoSubTypes> {
    private final Class<CASE> expectedCase;

    private final Matcher<? super CASE> matcher;

    private TwoSubTypesMatcher(Class<CASE> expectedCase, Matcher<? super CASE> matcher) {
        this.expectedCase = expectedCase;
        this.matcher = matcher;
    }

    public static TwoSubTypesMatcher<TwoSubTypes.TypeOne> caseOfTypeOne() {
        return caseOfTypeOne(null);
    }

    public static TwoSubTypesMatcher<TwoSubTypes.TypeOne> caseOfTypeOne(
            Matcher<? super TwoSubTypes.TypeOne> matcher) {
        return new TwoSubTypesMatcher<>(TwoSubTypes.TypeOne.class, matcher);
    }

    public static TwoSubTypesMatcher<TwoSubTypes.TypeTwo> caseOfTypeTwo() {
        return caseOfTypeTwo(null);
    }

    public static TwoSubTypesMatcher<TwoSubTypes.TypeTwo> caseOfTypeTwo(
            Matcher<? super TwoSubTypes.TypeTwo> matcher) {
        return new TwoSubTypesMatcher<>(TwoSubTypes.TypeTwo.class, matcher);
    }

    @Override
    public void describeTo(Description description) {
        if (matcher == null) {
            description.appendText("any case of ").appendText(expectedCase.getSimpleName());
        } else {
            description.appendText("case of ").appendText(expectedCase.getSimpleName())
                .appendText(", matching ").appendDescriptionOf(matcher);
        }
    }

    @Override
    protected boolean matchesSafely(TwoSubTypes item, Description mismatchDescription) {
        boolean matches = true;
        if (!expectedCase.isInstance(item)) {
            mismatchDescription.appendText("was a " + item.getClass().getSimpleName());
            matches = false;
        } else if (matcher != null && !matcher.matches(item)) {
            mismatchDescription.appendText("the ").appendText(item.getClass().getSimpleName()).appendText(" ");
            matcher.describeMismatch(item, mismatchDescription);
            matches = false;
        }
        return matches;
    }
}
