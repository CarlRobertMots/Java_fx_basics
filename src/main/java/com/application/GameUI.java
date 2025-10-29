package com.application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;

public class GameUI {
    private GameLogic logic;
    private Label turnLabel;

    public GameUI(GameLogic logic) {
        this.logic = logic;
        this.turnLabel = new Label("Turn: X");
        this.turnLabel.setFont(Font.font("Monospaced", 20));
    }

    public Scene createScene() {
        BorderPane layout = new BorderPane();

        layout.setTop(this.turnLabel);
        BorderPane.setAlignment(this.turnLabel, Pos.CENTER);

        GridPane boardLayout = createBoard();
        layout.setCenter(boardLayout);

        return new Scene(layout, 300, 350);
    }

    private GridPane createBoard() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(5);
        grid.setVgap(5);

        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                Button button = new Button(" ");
                button.setFont(Font.font("Monospaced", 40));
                button.setPrefSize(100, 100);

                // Add event handler
                setupButtonAction(button, x, y);

                grid.add(button, y, x);
            }
        }
        return grid;
    }

    private void setupButtonAction(Button button, int x, int y) {
        button.setOnAction(event -> {
            if (this.logic.isGameFinished() || !button.getText().equals(" ")) {
                return;
            }

            boolean moveSuccessful = this.logic.placeMark(x, y);

            if (moveSuccessful) {
                button.setText(this.logic.getCurrentPlayer().equals("O") ? "X" : "O");

                String winner = this.logic.getWinner();

                if (winner != null) {
                    if (winner.equals("Draw")) {
                        this.turnLabel.setText("Draw!");
                    } else {
                        this.turnLabel.setText("The winner is " + winner + "!");
                    }
                } else {
                    this.turnLabel.setText("Turn: " + this.logic.getCurrentPlayer());
                }
            }
        });
    }
}