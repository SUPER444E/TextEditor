package org.example;

import java.util.Stack;

public class TextEditor {

    private StringBuilder currentText = new StringBuilder();
    private Stack<TextOperation> UndoHistory = new Stack<>();

    public void display() {
        System.out.println("The current String is: " + currentText.toString());
    }

    public void addCharacter(char c) {
        TextOperation op = new TextOperation(TextOperation.Type.ADD, c );
        currentText.append(c);
        UndoHistory.push(op);
        display();
    }

    public void deleteCharacter() {
        if (currentText.length() > 0) {
            int lastindex = currentText.length() - 1;
            char removedChar = currentText.charAt(lastindex);

            currentText.deleteCharAt(lastindex);

            UndoHistory.push(new TextOperation(TextOperation.Type.DELETE,removedChar));

            display();

        } else {
            System.out.println("There is nothing to delete");
        }
    }

    public void undo() {
        if (UndoHistory.isEmpty()) {
            return;
        }
        TextOperation op = UndoHistory.pop();

        if (op.getType() == TextOperation.Type.ADD) {
            currentText.deleteCharAt(currentText.length() - 1);
        } else {
            currentText.append(op.getCharacter());
        }

        display();
    }


    public String getText() {
        return currentText.toString();
    }

}
