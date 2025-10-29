package com.application;

public class GameLogic {
    private String[][] board;
    private String currentPlayer;
    private boolean gameFinished;

    public GameLogic() {
        this.board = new String[3][3];
        this.currentPlayer = "X";
        this.gameFinished = false;
        initializeBoard();
    }

    private void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                this.board[i][j] = " ";
            }
        }
    }

    public boolean isGameFinished() {
        return this.gameFinished;
    }

    public String getCurrentPlayer() {
        return this.currentPlayer;
    }

    public String getWinner() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0].equals(board[i][1]) && board[i][0].equals(board[i][2]) && !board[i][0].equals(" ")) {
                this.gameFinished = true;
                return board[i][0];
            }
            if (board[0][i].equals(board[1][i]) && board[0][i].equals(board[2][i]) && !board[0][i].equals(" ")) {
                this.gameFinished = true;
                return board[0][i];
            }
        }

        // diagonals
        if (board[0][0].equals(board[1][1]) && board[0][0].equals(board[2][2]) && !board[0][0].equals(" ")) {
            this.gameFinished = true;
            return board[0][0];
        }
        if (board[0][2].equals(board[1][1]) && board[0][2].equals(board[2][0]) && !board[0][2].equals(" ")) {
            this.gameFinished = true;
            return board[0][2];
        }

        // Check for Draw )
        if (isBoardFull()) {
            this.gameFinished = true;
            return "Draw";
        }

        return null;
    }

    private boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (this.board[i][j].equals(" ")) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean placeMark(int x, int y) {
        if (x < 0 || x >= 3 || y < 0 || y >= 3 || !this.board[x][y].equals(" ") || this.gameFinished) {
            return false;
        }

        this.board[x][y] = this.currentPlayer;

        if (getWinner() == null) {
            switchPlayer();
        }

        return true;
    }

    private void switchPlayer() {
        this.currentPlayer = this.currentPlayer.equals("X") ? "O" : "X";
    }
}