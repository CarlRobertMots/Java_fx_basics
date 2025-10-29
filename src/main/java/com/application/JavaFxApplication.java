package com.application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.scene.Scene;

public class JavaFxApplication extends Application {

    @Override
    public void start(Stage window) {
        Label LoginTextComponent = new Label("Log in to see the exercise");

        FlowPane componentGroup = new FlowPane();
        componentGroup.getChildren().add(LoginTextComponent);

        Button CreateAccount = new Button("Create new Account");
        Button LogIn = new Button("Log in");


        componentGroup.getChildren().add(CreateAccount);
        componentGroup.getChildren().add(LogIn);

        Scene scene = new Scene(componentGroup);

        window.setScene(scene);
        window.show();
    }

    public static void main(String[] args) {
        launch(JavaFxApplication.class);
    }
}