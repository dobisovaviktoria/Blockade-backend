package Model;

import Model.Board;
import Model.Cell;

import java.util.ArrayList;
import java.util.Objects;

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

    public int rollDice() {
        dice.rollDice();
        return dice.getValue();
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
        while (!gameOver) {
            for (Participant player : getPlayers()) {
                rollDice();
                if (player instanceof AIOpponent) {
                    // let rule based system handle deciding what pawn to move where
                } else {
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