package no.stud.ntnu.gruppe5.logic;

import javafx.scene.control.TextField;

/**
 * This class is an extension of the TextField.
 * This class ensure that the TextField will only be given
 * characters compatible with the double class.
 * This in turn means that any input given to the field will be compatible
 * with the database format and the Transaction class
 */

public class DoubleField extends TextField {

    /**
     * Constructor for a doubleField object.
     * Default text (0.00) to help the user understand the format.
     */
    public DoubleField() {
        this.setPromptText("0.00"); // set default value
    }


    @Override
    public void replaceText(int start, int end, String text) {
        if (isValid(text)) {
            super.replaceText(start, end, text);
        }
    }

    @Override
    public void replaceSelection(String text) {
        if (isValid(text)) {
            super.replaceSelection(text);
        }
    }

    private boolean isValid(String text) {
        return text.matches("^\\d*\\.?\\d*$"); // matches digits and optional decimal point
    }

    public double getDouble() {
        String text = getText();
        return text.isEmpty() ? 0.0 : Double.parseDouble(text); // return 0.0 if empty
    }
}

