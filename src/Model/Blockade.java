package Model;

import Model.Board;

import java.util.LinkedList;
import java.util.Scanner;

public class Blockade extends Piece {

    public Blockade(Color color, int positionX, int positionY) {
        super(color, positionX, positionY);
    }
    private LinkedList<Piece> blockades;

    // Method to check if a move for a blockade is valid
    public boolean checkValidMove(Piece blockade, int steps, String direction) {
        // Direction for up,down,left,right
        // Current position of blockade
        int row = blockade.getX();
        int column = blockade.getY();

        if (steps == 0) {
            // base case ^
            // blockade.setPosition(true);
        } else {

            //rows and columns are placeholders need to be defined

            // Recursive case: Continue checking valid moves
            direction = direction.toLowerCase(); // Convert direction to lowercase for case insensitivity
            if (direction.equals("up") && row > 0 && isCell(row - 1, column)) {
                // Move up if the direction is up and there's a cell above
                checkValidMove(blockade, steps - 1, "up");
            }
            if (direction.equals("down") && row < Board.ROWS - 1 && isCell(row + 1, column)) {
                // Move down if the direction is down and there's a cell below
                checkValidMove(blockade, steps - 1, "down");
            }
            if (direction.equals("left") && column > 0 && isCell(row, column - 1)) {
                // Move left if the direction is left and there's a cell to the left
                checkValidMove(blockade, steps - 1, "left");
            }
            if (direction.equals("right") && column < Board.COLUMNS - 1 && isCell(row, column + 1)) {
                // Move right if the direction is right and there's a cell to the right
                checkValidMove(blockade, steps - 1, "right");
            }
        }
        return false;
    }

    // Method to move a blockade to a new position on the board
    public void moveBlockade(Piece blockade, int newX, int newY) {
        if (checkValidMove(blockade, newX, String.valueOf(newY))) {

            //idk why newX was converted and newY wasnt but im sure theres an issue someone in either this class or elsewhere

            blockade.move(newX, newY);
            System.out.println("Model.Blockade moved successfully to (" + newX + ", " + newY + ")");
        } else {
            System.out.println("Invalid move for the blockade");
        }
    }

    private boolean isCell(int row, int column) {
        // Implement logic to check if the cell at the specified row and column is valid
        // For example, check if the cell is not blocked by other pieces or blockades
        return true; // Placeholder, implement actual logic
    }

    // Method to prompt the user for coordinates and move a blockade accordingly
    public void placeOnBoard(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the coordinates to move the blockade (x y):");
        int newX = scanner.nextInt();
        int newY = scanner.nextInt();
        // Choose a blockade to move (you may want to implement logic to select a specific blockade)
        Piece blockade = blockades.getFirst(); // For example, choose the first blockade
        moveBlockade(blockade, newX, newY);
    }
}
