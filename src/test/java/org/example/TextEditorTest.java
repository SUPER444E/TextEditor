package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TextEditorTest {

    private TextEditor editor;

    @BeforeEach
    void setup() {
        editor = new TextEditor();
    }

    @Test
    void testAddNewCharacter() {
        editor.addCharacter('H');
        editor.addCharacter('i');
        assertEquals("Hi",editor.getText());
    }

    @Test
    void testDelete() {
        editor.addCharacter('j');
        editor.addCharacter('a');
        editor.addCharacter('v');
        editor.addCharacter('a');
        // string is "java"
        editor.deleteCharacter();
        //removed last character a
        // string is 'jav'
        assertEquals("jav",editor.getText());
    }

    @Test
    void testundo() {
        editor.addCharacter('j');
        editor.addCharacter('a');
        editor.addCharacter('v');
        editor.addCharacter('a');

        editor.deleteCharacter();
        editor.deleteCharacter();

        editor.undo();
        editor.undo();
        assertEquals("java",editor.getText());

    }

    @Test
    void testEmptyDelete() {
        editor.deleteCharacter();
    }

}
