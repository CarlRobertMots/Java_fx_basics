package com.application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextArea;

public class JavaFxSovellus extends Application {

    @Override
    public void start(Stage window) {
        BorderPane layout = new BorderPane();

        HBox hboxlayout = new HBox(10);
        hboxlayout.getChildren().add(new Button("first"));
        hboxlayout.getChildren().add(new Button("second"));
        hboxlayout.getChildren().add(new Button("third"));

        VBox texts = new VBox();
        texts.setSpacing(10);
        texts.getChildren().add(new Label("First"));
        texts.getChildren().add(new Label("Second"));
        texts.getChildren().add(new Label("Third"));

        GridPane gridLayout = new GridPane();
        for (int x = 1; x <= 3; x++) {
            for (int y = 1; y <= 3; y++) {
                gridLayout.add(new Button(" " + x + ", " + y), x, y);
            }
        }

        TextArea myTextArea = new TextArea("");

        layout.setTop(hboxlayout);
        layout.setLeft(texts);
        layout.setCenter(myTextArea);
        layout.setBottom(gridLayout);

        Scene view = new Scene(layout, 600, 400);

        window.setScene(view);
        window.setTitle("Multi Layout");
        window.show();
    }

    public static void main(String[] args) {
        launch(JavaFxSovellus.class);
    }
}