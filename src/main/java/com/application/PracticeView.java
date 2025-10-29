package com.application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class PracticeView {
    private Dictionary dictionary;
    private String word;

    public PracticeView(Dictionary dictionary) {
        this.dictionary = dictionary;
        this.word = this.dictionary.getRandomWord();
    }

    public Parent getView() {
        GridPane layout = new GridPane();

        // Components
        Label instructionLabel = new Label("Translate the word: '" + this.word + "'");
        TextField translationField = new TextField();
        Button checkButton = new Button("Check");
        Label feedbackLabel = new Label("");

        // Styling
        layout.setAlignment(Pos.CENTER);
        layout.setVgap(10);
        layout.setHgap(10);
        layout.setPadding(new Insets(10, 10, 10, 10));

        // Adding components
        layout.add(instructionLabel, 0, 0);
        layout.add(translationField, 0, 1);
        layout.add(checkButton, 0, 2);
        layout.add(feedbackLabel, 0, 3);

        // Event handler: checks the answer
        checkButton.setOnAction((event) -> {
            String answer = translationField.getText().trim();
            String correctTranslation = this.dictionary.get(word);

            if (answer.equalsIgnoreCase(correctTranslation)) {
                feedbackLabel.setText("Correct!");
            } else {
                feedbackLabel.setText("Incorrect. The translation is: " + correctTranslation);
            }

            // Prepare for the next word
            this.word = this.dictionary.getRandomWord();
            instructionLabel.setText("Translate the word: '" + this.word + "'");
            translationField.clear();
        });

        return layout;
    }
}