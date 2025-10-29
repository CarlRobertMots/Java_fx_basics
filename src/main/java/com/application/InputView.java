package com.application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class InputView {
    private Dictionary dictionary;

    public InputView(Dictionary dictionary) {
        this.dictionary = dictionary;
    }

    public Parent getView() {
        GridPane layout = new GridPane();

        // Components for input
        TextField wordField = new TextField();
        TextField translationField = new TextField();
        Button addButton = new Button("Add the word pair");

        // Styling
        layout.setAlignment(Pos.CENTER);
        layout.setVgap(10);
        layout.setHgap(10);
        layout.setPadding(new Insets(10, 10, 10, 10));

        // Adding components to layout (Labels and TextFields)
        layout.add(new Label("Word:"), 0, 0);
        layout.add(wordField, 0, 1);
        layout.add(new Label("Translation:"), 1, 0);
        layout.add(translationField, 1, 1);
        layout.add(addButton, 0, 2);

        // Event handler: adds the word pair to the dictionary
        addButton.setOnAction((event) -> {
            String word = wordField.getText().trim();
            String translation = translationField.getText().trim();

            this.dictionary.add(word, translation);

            // Clear fields after adding
            wordField.clear();
            translationField.clear();
        });

        return layout;
    }
}