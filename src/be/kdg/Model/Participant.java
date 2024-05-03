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

    protected void setValidCellToMoveTo(int steps, int row, int column, String direction, Board board, List<Coordinate> validCells) {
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

    public void movePawn(Pawn pawn, Board board, Dice dice) {
        validCells = new ArrayList<>();
        this.setValidCellToMoveTo(dice.getValue(), pawn.getY(), pawn.getX(), null, board, validCells);
        for (int i = 0; i < validCells.size(); i++) {
            board.getCells()[validCells.get(i).getY()][validCells.get(i).getX()].setPossiblePosition(true);
        }
    }


    public Map<Pawn, List<Coordinate>> getAllValidMoves() {
        return allValidMoves;
    }

    public Map<Pawn, List<Coordinate>> retrieveAllValidMoves(Board board, Dice dice) {
        Map<Pawn, List<Coordinate>> allPossibleValidMoves = new HashMap<>();
        for (Pawn pawn : this.getPawns()) {
            List<Coordinate> coordinates = new ArrayList<>();
            this.setValidCellToMoveTo(dice.getValue(), pawn.getY(), pawn.getX(), null, board, coordinates);
            allPossibleValidMoves.put(pawn, coordinates);
        }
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