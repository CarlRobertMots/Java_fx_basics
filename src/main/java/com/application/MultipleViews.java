package com.application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MultipleViews extends Application {


    private TextField usernameField;

    @Override
    public void start(Stage window) throws Exception {

        // Login View
        Label instructionText = new Label("Enter your username:");
        usernameField = new TextField();
        Button loginButton = new Button("Log in");

        // Error message label (though we might not need it for a simple transition)
        Label statusMessage = new Label("Ready to log in.");

        // Creating layout and adding components
        GridPane loginLayout = new GridPane();

        loginLayout.add(instructionText, 0, 0);
        loginLayout.add(usernameField, 0, 1);
        loginLayout.add(loginButton, 0, 2);
        loginLayout.add(statusMessage, 0, 3);

        // Styling the layout
        loginLayout.setPrefSize(300, 180);
        loginLayout.setAlignment(Pos.CENTER);
        loginLayout.setVgap(10);
        loginLayout.setHgap(10);
        loginLayout.setPadding(new Insets(20, 20, 20, 20));

        // Login Scene
        Scene loginView = new Scene(loginLayout);


        // Adding an event handler to the login button.
        loginButton.setOnAction((event) -> {
            String username = usernameField.getText();

            if (username.trim().isEmpty()) {
                statusMessage.setText("Please enter a username.");
                return;
            }

            // Create the personalized Welcome Label
            Label welcomeText = new Label("Welcome, " + username + "!");

            // Create the Welcome Layout
            StackPane welcomeLayout = new StackPane();
            welcomeLayout.setPrefSize(300, 180);
            welcomeLayout.getChildren().add(welcomeText);
            welcomeLayout.setAlignment(Pos.CENTER);

            Scene welcomeView = new Scene(welcomeLayout);

            window.setScene(welcomeView);
        });

        // Set the initial scene and show the window
        window.setScene(loginView);
        window.setTitle("Login");
        window.show();
    }

    public static void main(String[] args) {
        launch(MultipleViews.class);
    }
}
