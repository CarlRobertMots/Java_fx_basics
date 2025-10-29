package com.application;

import javafx.application.Application;
import javafx.stage.Stage;

public class tictactoe extends Application {

    @Override
    public void start(Stage window) {
        GameLogic logic = new GameLogic();
        GameUI ui = new GameUI(logic);

        window.setScene(ui.createScene());
        window.setTitle("Tic-Tac-Toe");
        window.show();
    }

    public static void main(String[] args) {
        launch(tictactoe.class);
    }
}