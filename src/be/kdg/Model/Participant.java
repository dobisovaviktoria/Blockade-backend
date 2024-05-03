package be.kdg.Model;

import java.util.*;

public abstract class Participant {
    private int id;
    private String name;
    private Colors colors;
    private final ArrayList<Pawn> pawns = new ArrayList<>();
    List<Coordinate> validCells;
    private final Map<Pawn, List<Coordinate>> allValidMoves = new HashMap<>();

    // Constructor
    public Participant(String name, Colors colors) {
        this.name = name;
        this.colors = colors;
        initializePawns();
    }

    public Participant(String name) {
        this.name = name;
    }

    public boolean hasPawn(Pawn pawn) {
        return pawns.contains(pawn);
    }

    private void initializePawns() {
        for (int i = 0; i < 5; i++) {
            pawns.add(new Pawn(getColor(), getColor().getStartX(), getColor().getStartY()));
        }
    }

    public void turn(Dice dice) {
        dice.rollDice();
    }

    /**
     * This method sets the valid cells that a pawn can move to.
     * It is a recursive method that checks the cells in all four directions from the current cell.
     * It stops when it reaches the edge of the board or a block.
     *
     * @param steps The number of steps the pawn can move.
     * @param row The current row.
     * @param column The current column.
     * @param direction The direction from which the current cell was reached.
     * @param board The game board.
     * @param validCells The list of valid cells to move to.
     */
    protected void setValidCellToMoveTo(int steps, int row, int column, String direction, Board board, List<Coordinate> validCells) {
        // If the pawn has no more steps to take, add the current cell to the list of valid cells.
        if (steps == 0) {
            validCells.add(new Coordinate(column, row));
        } else {
            // If the current cell is not occupied by a block, check the cells in all four directions.
            if (!(board.cells[row][column].getIsOccupiedBy() instanceof Block)) {
                // Check the cell above the current cell.
                if (row > 0 && !Objects.equals(direction, "down") && board.cells[row - 1][column].isCell()) {
                    setValidCellToMoveTo(steps - 1, row - 1, column, "up", board, validCells);
                }
                // Check the cell below the current cell.
                if (row < board.cells.length - 1 && !Objects.equals(direction, "up") && board.cells[row + 1][column].isCell()) {
                    setValidCellToMoveTo(steps - 1, row + 1, column, "down", board, validCells);
                }
                // Check the cell to the left of the current cell.
                if (column > 0 && !Objects.equals(direction, "left") && board.cells[row][column - 1].isCell()) {
                    setValidCellToMoveTo(steps - 1, row, column - 1, "right", board, validCells);
                }
                // Check the cell to the right of the current cell.
                if (column < board.cells[row].length - 1 && !Objects.equals(direction, "right") && board.cells[row][column + 1].isCell()) {
                    setValidCellToMoveTo(steps - 1, row, column + 1, "left", board, validCells);
                }
            }
        }
    }

    /**
     * Moves the pawn on the board according to the dice roll.
     *
     * @param pawn The pawn to be moved.
     * @param board The game board.
     * @param dice The dice used for the roll.
     */
    public void movePawn(Pawn pawn, Board board, Dice dice) {
        // Initialize a list to store the valid cells for the pawn to move to
         validCells = new ArrayList<>();

        // Calculate the valid cells for the pawn to move to based on the dice roll
        this.setValidCellToMoveTo(dice.getValue(), pawn.getY(), pawn.getX(), null, board, validCells);

        // Set the possible position of each valid cell to true
        for (Coordinate coordinate : validCells) {
            board.getCells()[coordinate.getY()][coordinate.getX()].setPossiblePosition(true);
        }
    }


    public Map<Pawn, List<Coordinate>> getAllValidMoves() {
        return allValidMoves;
    }

    /**
     * Retrieves all the valid moves for each pawn on the board.
     *
     * @param board The game board.
     * @param dice The dice used for the roll.
     * @return A map containing the pawn as the key and a list of valid coordinates as the value.
     */
    public Map<Pawn, List<Coordinate>> retrieveAllValidMoves(Board board, Dice dice) {
        // Create a map to store the valid moves for each pawn
        Map<Pawn, List<Coordinate>> allPossibleValidMoves = new HashMap<>();

        // Iterate through each pawn on the board
        for (Pawn pawn : this.getPawns()) {
            // Create a list to store the valid coordinates for the current pawn
            List<Coordinate> coordinates = new ArrayList<>();

            // Calculate the valid coordinates for the current pawn based on the dice roll
            this.setValidCellToMoveTo(dice.getValue(), pawn.getY(), pawn.getX(), null, board, coordinates);

            // Add the current pawn and its valid coordinates to the map
            allPossibleValidMoves.put(pawn, coordinates);
        }

        // Return the map containing all the valid moves for each pawn
        return allPossibleValidMoves;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Colors getColor() {
        return colors;
    }

    public void setColor(Colors colors) {
        this.colors = colors;
    }

    public ArrayList<Pawn> getPawns() {
        return pawns;
    }

    public List<Coordinate> getValidCells() {
        return validCells;
    }

    public void clearValidCells() {

    }

    @Override
    public String toString() {
        return
                "name='" + name + '\'' +
                        ", colors=" + colors;
    }
}