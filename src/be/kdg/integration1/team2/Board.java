package be.kdg.integration1.team2;


import java.util.Arrays;

public class Board {
    public static void main(String[] args) {
        Board board1 = new Board();
        board1.printBoard(board1.createBoard());
    }
    public void checkWin(){}
    public char[][] createBoard() {
        char[][] board = new char[5][5];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                board[i][j] = ' ';
            }
            System.out.println(Arrays.deepToString(board));
        }
        return board;
    }
    public static void printBoard(char[][] board) {
        System.out.println("    a   b   c   d   e");
        for (int i = 0; i < board.length; i++) {
            System.out.print(i + 1 + "  ");
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(" " + board[i][j] + " ");
                if (j < board[i].length - 1) {
                    System.out.print("|");
                }
            }
            if (i < board.length - 1) {
                System.out.println("\n   ---+---+---+---+---");
            }
        }
    }




    Square[] squares ;


}
