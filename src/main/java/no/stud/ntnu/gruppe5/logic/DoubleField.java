package no.stud.ntnu.gruppe5.logic;

import javafx.scene.control.TextField;

public class DoubleField extends TextField {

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
