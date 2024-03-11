package be.kdg.Model;

import java.util.*;

public class GameSession {
    private ArrayList<Coordinate> validCellToMoveTo = new ArrayList<>();
    private boolean gameOver = false;
    private Board board = new Board();
    private Dice dice = new Dice();
    private ArrayList<Participant> players;

    public GameSession(ArrayList<Participant> players) {
        this.players = players;
    }

    public ArrayList<Participant> getPlayers() {
        return players;
    }

    public void setPlayers(ArrayList<Participant> players) {
        this.players = players;
    }

    public void createTable() {
    }

    public void viewLeaderBoard() {
    }


    private void setValidCellToMoveTo(int steps, int row, int column, String direction) {
        if (steps == 0) {
            validCellToMoveTo.add(new Coordinate(row, column));
        } else {
            if (row > 0 && !Objects.equals(direction, "down") && board.cells[row - 1][column].isCell()) {
                setValidCellToMoveTo(steps - 1, row - 1, column, "up");
            }
            if (row < board.cells.length - 1 && !Objects.equals(direction, "up") && board.cells[row + 1][column].isCell()) {
                setValidCellToMoveTo(steps - 1, row + 1, column, "down");
            }
            if (column > 0 && !Objects.equals(direction, "left") && board.cells[row][column - 1].isCell()) {
                setValidCellToMoveTo(steps - 1, row, column - 1, "right");
            }
            if (column < board.cells[row].length - 1 && !Objects.equals(direction, "right") && board.cells[row][column + 1].isCell()) {
                setValidCellToMoveTo(steps - 1, row, column + 1, "left");
            }
        }
    }
    private ArrayList<Coordinate> getValidCellToMoveTo(){
        return this.validCellToMoveTo;
    }
    public void startGameLoop() {
        Scanner scanner = new Scanner(System.in);
        while (!gameOver) {
            for (Participant player : getPlayers()) {
                if (player instanceof AIOpponent) {
                    dice.rollDice();
                    System.out.println("dice rolled " + dice.getValue() + " for " + player.getName());
                    // let rule based system handle deciding what pawn to move where
                } else {
                    System.out.println(player.getName()+ " turn");
                    System.out.println("enter roll ");
                    String input = scanner.nextLine();
                    dice.rollDice();
                    setValidCellToMoveTo(dice.getValue(), player.getPawns().get(1).getY(), player.getPawns().get(1).getY(), null);
                    // a temporary method to display the board, replace it later with javaFX
                    displayBoard(validCellToMoveTo);
                    validCellToMoveTo.clear();
                }
            }
        }
    }


public void movePawn(Pawn pawn, Cell futurePosition) {
        // TODO
        if (futurePosition.isOccupiedBy() == null) {
            //pawn.setX(futurePosition.getX());
            //pawn.setY();
        } else {
            if (futurePosition.isOccupiedBy() instanceof Pawn)   {
                capture(pawn);
            }
        }
    }

    public void capture(Pawn pawn){
        Color color = pawn.getColor();
        Coordinate coordinate = new Coordinate(pawn.getX(), pawn.getY());
        coordinate.setX(color.getStartX());
        coordinate.setY(color.getStartY());
    }

    public void updateBoard() {

    }
    private void displayBoard(ArrayList<Coordinate> coordinates){
        Board board1 = new Board();
        for (Coordinate coordinate : coordinates) {
            board1.cells[coordinate.getX()][coordinate.getY()].setPossiblePosition(true);
        }
        System.out.println(board1);
    }

}