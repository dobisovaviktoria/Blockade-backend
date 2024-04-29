package be.kdg.Model;

import java.util.*;

public class GameSession {
    private int id;
    private boolean gameOver = false;
    public String winner;
    private Board board = new Board();
    private Dice dice = new Dice();
    private ArrayList<Participant> players;
    private Player currentPlayer;
    private int whichPlayer = 0;
    private int duration;
    private Pawn currentPawn;

    public GameSession(ArrayList<Participant> players) {
        this.players = players;
    }

    public GameSession(int id, int duration, String winner) {
        this.id = id;
        this.duration = duration;
        this.winner = winner;
    }

    public ArrayList<Participant> getPlayers() {
        return players;
    }

    public void setPlayers(ArrayList<Participant> players) {
        this.players = players;
    }

    public void startGameLoop() {
        Participant player = getPlayers().get(whichPlayer);
        if (player instanceof AIOpponent) {
            player.turn(dice);
            //player.movePawn();
            // let rule based system handle deciding what pawn to move where
        } else {

            currentPlayer = (Player) player;
            player.turn(dice);
            //player.movePawn(1, board, dice);
            currentPlayer.setNumberOfMoves(currentPlayer.getNumberOfMoves() + 1);
            if (whichPlayer < getPlayers().size() - 1) {
                whichPlayer++;
            } else {
                whichPlayer = 0;
            }
            System.out.println(dice.getValue());
        }
    }


    public Dice getDice() {
        return dice;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public String getWinner() {
        return winner;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public Pawn getCurrentPawn() {
        return currentPawn;
    }

    public void setCurrentPawn(Pawn currentPawn) {
        this.currentPawn = currentPawn;
    }
    public void clearValidCells(){
        if (this.currentPlayer.getValidCells() != null ) {
            for (Coordinate coordinate : this.currentPlayer.getValidCells()) {
                int x = coordinate.getX();
                int y = coordinate.getY();
                board.getCells()[y][x].setPossiblePosition(false);
            }
            this.currentPlayer.validCells.clear();
        }
    }
}