package be.kdg.Model;

import java.util.ArrayList;

public class Board {
    static final int COLUMNS = 17;
    static final int ROWS = 16;

    public static Cell[][] cells = new Cell[ROWS][COLUMNS];
    private int activePawn;
    private final ArrayList<Block> blockades = new ArrayList<>();

    /**
     * Initializes the game board by setting up the cells and blockades.
     * This method populates the cells with specific configurations to represent the game board layout.
     */
    private void initialize() { // hardcoded until JavaFX
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                cells[i][j] = new Cell();
            }
        }
        // Goal
        cells[0][8].setCell(true);
        // 1st row
        for (int i = 0; i < COLUMNS; i++) {
            cells[1][i].setCell(true);
        }
        cells[1][8].setIsOccupiedBy(new Block(1, 8));
        // 2nd row
        cells[2][0].setCell(true);
        cells[2][16].setCell(true);
        // 3rd row
        for (int i = 0; i < COLUMNS; i++) {
            cells[3][i].setCell(true);
        }
        cells[3][8].setIsOccupiedBy(new Block(3, 8));
        // 4th row
        cells[4][8].setIsOccupiedBy(new Block(4, 8));
        cells[4][8].setCell(true);
        // 5th row
        for (int i = 6; i < 11; i++) {
            cells[5][i].setCell(true);
        }
        cells[5][8].setIsOccupiedBy(new Block(5, 8));
        // row 6
        cells[6][6].setCell(true);
        cells[6][10].setCell(true);
        // row 7
        for (int i = 4; i < 13; i++) {
            cells[7][i].setCell(true);
        }
        cells[7][6].setIsOccupiedBy(new Block(7, 6));
        cells[7][10].setIsOccupiedBy(new Block(7, 10));
        // row 8
        cells[8][4].setCell(true);
        cells[8][12].setCell(true);
        // row 9
        for (int i = 2; i < 15; i++) {
            cells[9][i].setCell(true);
        }
        // row 10
        cells[10][2].setCell(true);
        cells[10][6].setCell(true);
        cells[10][10].setCell(true);
        cells[10][14].setCell(true);
        // row 11
        for (int i = 0; i < COLUMNS; i++) {
            cells[11][i].setCell(true);
        }
        cells[11][0].setIsOccupiedBy(new Block(11, 0));
        cells[11][4].setIsOccupiedBy(new Block(11, 4));
        cells[11][8].setIsOccupiedBy(new Block(11, 8));
        cells[11][12].setIsOccupiedBy(new Block(11, 12));
        cells[11][16].setIsOccupiedBy(new Block(11, 16));

        // row 12
        cells[12][0].setCell(true);
        cells[12][4].setCell(true);
        cells[12][8].setCell(true);
        cells[12][12].setCell(true);
        cells[12][16].setCell(true);
        // row 13
        for (int i = 0; i < COLUMNS; i++) {
            cells[13][i].setCell(true);
        }
        // row 14
        cells[14][2].setCell(true);
        cells[14][6].setCell(true);
        cells[14][10].setCell(true);
        cells[14][14].setCell(true);
    }

    public Board() {
        initialize();
        collectBlocks();
    }

    public Cell[][] getCells() {
        return cells;
    }

    public void setCells(Cell[][] cells) {
        this.cells = cells;
    }

    public int getActivePawn() {
        return activePawn;
    }

    public void setActivePawn(int activePawn) {
        this.activePawn = activePawn;
    }

    public ArrayList<Block> getBlockades() {
        return blockades;
    }

    // Other methods for managing barriers
    /**
     * Collects all blockades from the game board and stores them in the blockades list.
     * If the blockades list is not empty, it first clears the list.
     */
    public void collectBlocks() {
        // Clear the blockades list if it's not empty
        if (!blockades.isEmpty()) {
            blockades.clear();
        }

        // Iterate over each cell in the game board
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                Piece piece = cells[i][j].getIsOccupiedBy();

                // If the piece is an instance of Block, cast it and add it to the blockades list
                if (piece instanceof Block) {
                    blockades.add((Block) piece);
                }
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        int cellPadding = 3; // Define the fixed width for each cell

        // Add column labels (A, B, C, ...)
        builder.append("   "); // Leading spaces for row numbers and alignment
        for (int j = 0; j < 17; j++) {
            char columnLabel = (char) ('A' + j);
            builder.append(String.format("%-" + cellPadding + "s", columnLabel));
        }
        builder.append("\n");

        // Add grid rows with row numbers
        for (int i = 0; i < 15; i++) {
            // Add row number (1, 2, 3, ...) with padding
            builder.append(String.format("%-" + cellPadding + "d", i)); // Add 1 to row index for 1-based numbering

            // Add grid cells with padding
            for (int j = 0; j < 17; j++) {
                builder.append(String.format("%-" + cellPadding + "s", cells[i][j]));
            }
            builder.append("\n"); // New line after each row
        }

        return builder.toString();
    }
}