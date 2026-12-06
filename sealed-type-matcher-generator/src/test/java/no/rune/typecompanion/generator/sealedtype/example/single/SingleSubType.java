package no.rune.typecompanion.generator.sealedtype.example.single;

sealed interface SingleSubType {

    record SingleImpl(String text) implements SingleSubType {}

}
