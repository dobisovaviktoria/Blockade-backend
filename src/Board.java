import java.util.ArrayList;

public class Board { //17*14
    Cell[][] cells = new Cell[15][17];
    public static int rows; //17*14
    public static int columns;
    private int activePawn;
    private int gridSize;
    private int duration;
    private ArrayList<Blockade> blockades;

    private void initialize() { // hardcoded until JavaFX
        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 17; j++) {
                cells[i][j] = new Cell();
            }
        }
        // Goal
        cells[0][8].setCell(true);
        // 1st row
        for (int i = 0; i < 17; i++) {
            cells[1][i].setCell(true);
        }
        cells[2][0].setCell(true);
        cells[2][16].setCell(true);
        for (int i = 0; i < 17; i++) {
            cells[3][i].setCell(true);
        }
        cells[4][8].setCell(true);
        for (int i = 6; i < 11; i++) {
            cells[5][i].setCell(true);
        }
        // row 6
        cells[6][6].setCell(true);
        cells[6][10].setCell(true);
        // row 7
        for (int i = 4; i < 13; i++) {
            cells[7][i].setCell(true);
        }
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
        for (int i = 0; i < 17; i++) {
            cells[11][i].setCell(true);
        }
        // row 12
        cells[12][0].setCell(true);
        cells[12][4].setCell(true);
        cells[12][8].setCell(true);
        cells[12][12].setCell(true);
        cells[12][16].setCell(true);
        // row 13
        for (int i = 0; i < 17; i++) {
            cells[13][i].setCell(true);
        }
        cells[14][2].setCell(true);
        cells[14][6].setCell(true);
        cells[14][10].setCell(true);
        cells[14][14].setCell(true);
    }

    public Board() {
        //blockades = new ArrayList<>();
        initialize();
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

    public int getGridSize() {
        return gridSize;
    }

    public void setGridSize(int gridSize) {
        this.gridSize = gridSize;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public ArrayList<Blockade> getBlockades() {
        return blockades;
    }

    public void setBlockades(ArrayList<Blockade> blockades) {
        this.blockades = blockades;
    }

    public void placeBarrier(Blockade blockade) {
        blockades.add(blockade);
        // Add barrier/white pieces to the collection
    }

    // Other methods for managing barriers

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
            builder.append(String.format("%-" + cellPadding + "d", i + 1)); // Add 1 to row index for 1-based numbering

            // Add grid cells with padding
            for (int j = 0; j < 17; j++) {
                builder.append(String.format("%-" + cellPadding + "s", cells[i][j]));
            }
            builder.append("\n"); // New line after each row
        }

        return builder.toString();
    }
}