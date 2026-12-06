package no.rune.typecompanion.generator.sealedtype.example.two;

sealed interface TwoSubTypes {

    record TypeOne(String name, int number) implements TwoSubTypes {}

    record TypeTwo(String name, long biggerNumber)  implements TwoSubTypes {}

    String name();

}
