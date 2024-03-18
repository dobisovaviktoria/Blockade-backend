package be.kdg.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public abstract class Participant {
    private int id;
    private String name;
    private Color color;
    private final ArrayList<Pawn> pawns = new ArrayList<>();
    List<Coordinate> validCells;

    // Constructor
    public Participant(String name, Color color) {
        this.name = name;
        this.color = color;
        initializePawns();
    }

    private void initializePawns() {
        for (int i = 0; i < 5; i++) {
            pawns.add(new Pawn(getColor(), getColor().getStartX(), getColor().getStartY()));
        }
    }
    public void turn(Dice dice){
        ArrayList<Coordinate> validCellToMoveTo = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
//        System.out.println(name + " turn");
//        System.out.println("enter roll ");
//        String input = scanner.nextLine();
        dice.rollDice();
//        System.out.println("dice rolled " + dice.getValue() + " for " + name);
    }

    private void setValidCellToMoveTo(int steps, int row, int column, String direction, Board board, List<Coordinate> validCells) {
            if (steps == 0) {
                validCells.add(new Coordinate(column, row));
            } else {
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

    public void movePawn(int index, Board board, Dice dice){
        Scanner scanner = new Scanner(System.in);
        validCells = new ArrayList<>();
        this.setValidCellToMoveTo(dice.getValue(), pawns.get(index).getY(), pawns.get(index).getX(), null, board, validCells);
//        System.out.println(validCells);
//        System.out.println("enter x :");
//        int x = scanner.nextInt();
//        System.out.println("enter y :");
//        int y = scanner.nextInt();
//        if (validCells.contains(new Coordinate(x , y))){
//            pawns.get(index).setPosition(x , y);
//            board.cells[y][x].setOccupied(true);
//            System.out.println(board);
//            board.cells[y][x].setOccupied(false);
//        }else {
//            System.out.println("wrong move");
//        }
//        validCells.clear();
    }

    public void kickoutPlayer(Pawn pawn){
        pawn.setPosition(pawn.getColor().getStartX(), pawn.getColor().getStartY());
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

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public ArrayList<Pawn> getPawns() {
        return pawns;
    }

    public List<Coordinate> getValidCells() {
        return validCells;
    }

    @Override
    public String toString() {
        return
                "name='" + name + '\'' +
                ", color=" + color +
                ", pawns=" + pawns ;
    }
}