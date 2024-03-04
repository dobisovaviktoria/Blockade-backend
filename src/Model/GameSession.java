package Model;

import Model.Board;
import Model.Cell;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class GameSession {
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


    public void checkValidMove(int steps, int row, int column, String direction) {
        if (steps == 0) {
            board.cells[row][column].setPosition(true);
        } else {
            if (row > 0 && !Objects.equals(direction, "down") && board.cells[row - 1][column].isCell()) {
                checkValidMove(steps - 1, row - 1, column, "up");
            }
            if (row < board.cells.length - 1 && !Objects.equals(direction, "up") && board.cells[row + 1][column].isCell()) {
                checkValidMove(steps - 1, row + 1, column, "down");
            }
            if (column > 0 && !Objects.equals(direction, "left") && board.cells[row][column - 1].isCell()) {
                checkValidMove(steps - 1, row, column - 1, "right");
            }
            if (column < board.cells[row].length - 1 && !Objects.equals(direction, "right") && board.cells[row][column + 1].isCell()) {
                checkValidMove(steps - 1, row, column + 1, "left");
            }
        }
    }

    public void startGameLoop() {
        Scanner scanner = new Scanner(System.in);
        while (!gameOver) {
            for (Participant player : getPlayers()) {
                if (player instanceof AIOpponent) {
                    dice.rollDice();
                    System.out.println("dice rolled " + dice.getValue() + "for" + player.getName());
                    // let rule based system handle deciding what pawn to move where
                } else {
                    System.out.println(player.getName()+ " turn");
                    System.out.println("enter roll ");
                    String input = scanner.nextLine();
                    dice.rollDice();
                    System.out.println("dice rolled " + dice.getValue() + " for " + player.getName());
                    /* the idea here is that the player will click on one of his pawns
                    checkValidMove() will trigger for that pawn
                     */
                    // TODO: create functions to handle player inputs and make it more readable lol
                    checkValidMove(dice.getValue(), player.getPawns().get(1).getX(), player.getPawns().get(1).getY(), "up");
                    //movePawn(player.getPawns().get(1), );
                }
            }
        }
    }


    public void capture() {

    }

    public void movePawn(Pawn pawn, Cell futurePosition) {
        // TODO
        if (futurePosition.getIsOccupiedBy() == null) {
            //pawn.setX(futurePosition.getX());
            //pawn.setY();
        } else {
            if (futurePosition.getIsOccupiedBy() instanceof Pawn)   {
                capture();
            }
        }
    }

    public void end() {

    }

    public void load() {

    }

    public void updateBoard() {

    }

    public Board getBoard(){
        return  this.board;
    }

}