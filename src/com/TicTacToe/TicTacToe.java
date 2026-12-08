package com.TicTacToe;


import java.util.Scanner;

class Player {
    private String name;
    private char symbol;

    Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public char getSymbol() {
        return symbol;
    }
}

class Board {
    private char[][] board = new char[3][3];

    Board() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    public void displayBoard() {
        System.out.println("-------------");

        for (int i = 0; i < 3; i++) {
            System.out.print("| ");

            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }

            System.out.println();
            System.out.println("-------------");
        }
    }

    public boolean makeMove(int row, int col, char symbol) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        if (board[row][col] != ' ') {
            return false;
        }

        board[row][col] = symbol;
        return true;
    }

    public boolean checkWinner(char symbol) {

        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol &&
                board[i][1] == symbol &&
                board[i][2] == symbol) {
                return true;
            }

            if (board[0][i] == symbol &&
                board[1][i] == symbol &&
                board[2][i] == symbol) {
                return true;
            }
        }

        if (board[0][0] == symbol &&
            board[1][1] == symbol &&
            board[2][2] == symbol) {
            return true;
        }

        if (board[0][2] == symbol &&
            board[1][1] == symbol &&
            board[2][0] == symbol) {
            return true;
        }

        return false;
    }

    public boolean isFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}

public class TicTacToe {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Player p1 = new Player("Player 1", 'X');
        Player p2 = new Player("Player 2", 'O');

        Board board = new Board();

        Player currentPlayer = p1;

        while (true) {

            board.displayBoard();

            System.out.println(currentPlayer.getName()
                    + " (" + currentPlayer.getSymbol() + ")");

            System.out.print("Enter row (0-2): ");
            int row = sc.nextInt();

            System.out.print("Enter column (0-2): ");
            int col = sc.nextInt();

            if (!board.makeMove(row, col,
                    currentPlayer.getSymbol())) {

                System.out.println("Invalid move! Try again.");
                continue;
            }

            if (board.checkWinner(currentPlayer.getSymbol())) {
                board.displayBoard();
                System.out.println(currentPlayer.getName()
                        + " wins!");
                break;
            }

            if (board.isFull()) {
                board.displayBoard();
                System.out.println("Match Draw!");
                break;
            }

            currentPlayer = (currentPlayer == p1) ? p2 : p1;
        }

        sc.close();
    }
}
