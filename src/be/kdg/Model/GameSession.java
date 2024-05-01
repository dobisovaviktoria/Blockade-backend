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
    private Piece currentPiece;

    public GameSession(ArrayList<Participant> players) {
        this.players = players;
    }

    public GameSession(int id, int duration, String winner) {
        this.id = id;
        this.duration = duration;
        this.winner = winner;
        this.currentPiece = null;
    }

    public ArrayList<Participant> getPlayers() {
        return players;
    }

    public void setPlayers(ArrayList<Participant> players) {
        this.players = players;
    }

    public void startGameLoop() {
        while (!gameOver)   {
            for (Participant participant : players)   {
                if (participant instanceof AIOpponent)  {
                    System.out.println("AI making a move");
                    // TODO determine the facts & fire rule -> end of turn
                } else {
                    participant.turn(dice);
                    currentPlayer = (Player) participant;
                    currentPlayer.setNumberOfMoves(currentPlayer.getNumberOfMoves() + 1);
                }
            }
        }
        /*Participant player = getPlayers().get(whichPlayer);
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
        }*/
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

    public Piece getCurrentPiece() {
        return currentPiece;
    }

    public void setCurrentPiece(Piece currentPiece) {
        this.currentPiece = currentPiece;
    }
    public void clearValidCells(){
        for (int row = 0; row < 14; row++) {
            for (int col = 0; col < 17; col++) {
                Cell cell = board.getCells()[row][col];
                if (cell.isPossiblePosition()){
                    cell.setPossiblePosition(false);
                }
            }
        }
        if (this.currentPlayer.validCells != null){
            this.currentPlayer.validCells.clear();
        }
    }

    public boolean endMoveAIPossible() {
        // TODO how do I know which player's turn it is
        return false;
    }

    public boolean endMovePlayerPossible() {
        return false;
    }

    public boolean otherFactPossible() {
        return false;
    }

    public boolean endWinningPositionAIPossible() {
        return false;
    }

    public boolean endWinningPositionPlayerPossible() {
        return false;
    }

    public void determineRandomMove(Move move) {
    }

    public void determineEndMove(Move move) {
    }
}