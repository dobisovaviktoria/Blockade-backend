package be.kdg.Model;

import java.util.*;

public class AIOpponent extends Participant {

    public AIOpponent(Colors colors) {
        super("CPU", colors);
    }

    public ArrayList<Coordinate> getAllValidMoves(Board board, Dice dice) {
        Map<Pawn, List<Coordinate>> allPossibleValidMoves = new HashMap<>();
        List<Coordinate> coordinates = new ArrayList<>();
        for (Pawn pawn : this.getPawns()) {
            coordinates.add(this.setValidCellToMoveTo(dice.getValue(), pawn.getY(), pawn.getX(), null, board, coordinates);
            allPossibleValidMoves.put(pawn, coordinates);
        }

    }

    protected void setAllValidCellToMoveTo(int steps, int row, int column, String direction, Board board, Map<Pawn, List<Coordinate>> validCells) {
        if (steps == 0) {
            validCells.add(new Coordinate(column, row));
        } else {
            if (!(board.cells[row][column].getIsOccupiedBy() instanceof Block)) {
                if (row > 0 && !Objects.equals(direction, "down") && board.cells[row - 1][column].isCell()) {
                    setValidCellToMoveTo(steps - 1, row - 1, column, "up", board, validCells);
                }
                if (row < board.cells.length - 1 && !Objects.equals(direction, "up") && board.cells[row + 1][column].isCell()) {
                    setValidCellToMoveTo(steps - 1, row + 1, column, "down", board, validCells);
                }
                if (column > 0 && !Objects.equals(direction, "left") && board.cells[row][column - 1].isCell()) {
                    setValidCellToMoveTo(steps - 1, row, column - 1, "right", board, validCells);
                }
                if (column < board.cells[row].length - 1 && !Objects.equals(direction, "right") && board.cells[row][column + 1].isCell()) {
                    setValidCellToMoveTo(steps - 1, row, column + 1, "left", board, validCells);
                }
            }
        }

    }

}
