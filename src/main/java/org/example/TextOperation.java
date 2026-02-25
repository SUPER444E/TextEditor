package org.example;

public class TextOperation {

    public enum Type {ADD, DELETE}

    private final Type type;
    private final char character;

    public TextOperation(Type type, char character) {
        this.character = character;
        this.type = type;
    }

    public char getCharacter() {
        return character;
    }

    public Type getType() {
        return type;
    }
}
