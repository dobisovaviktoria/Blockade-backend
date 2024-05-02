package be.kdg.Model;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class GameSession {
    private int id;
    private boolean gameOver = false;
    public String winner;
    private Board board = new Board();
    private Dice dice = new Dice();
    private boolean moveMade;
    private ArrayList<Participant> participants;
    public Participant currentParticipant;
    private int duration;
    private Piece currentPiece;

    public GameSession(ArrayList<Participant> participants) {
        this.participants = participants;
        this.currentParticipant = this.participants.getFirst();
        this.moveMade = false;
    }

    public GameSession(int id, int duration, String winner) {
        this.id = id;
        this.duration = duration;
        this.winner = winner;
        this.currentPiece = null;
    }

    public ArrayList<Participant> getPlayers() {
        return participants;
    }

    public void setPlayers(ArrayList<Participant> players) {
        this.participants = players;
    }

    public void setNextParticipant() {
        int indexOfPreviousParticipant = participants.indexOf(this.currentParticipant);
        if (indexOfPreviousParticipant < participants.size() - 1) {
            this.currentParticipant = participants.get(indexOfPreviousParticipant + 1);
        } else {
            this.currentParticipant = participants.getFirst();
        }
    }

    public Participant getNextParticipant() {
        int indexOfPreviousParticipant = participants.indexOf(this.currentParticipant);
        if (indexOfPreviousParticipant < participants.size() - 1) {
            return participants.get(indexOfPreviousParticipant + 1);
        } else {
            return participants.getFirst();
        }
    }

    public ArrayList<Participant> getParticipants() {
        return participants;
    }

    public Dice getDice() {
        return dice;
    }

    public Participant getCurrentParticipant() {
        return currentParticipant;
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

    public boolean isMoveMade() {
        return moveMade;
    }

    public void setMoveMade(boolean moveMade) {
        this.moveMade = moveMade;
    }

    public void clearValidCells() {
        for (int row = 0; row < 14; row++) {
            for (int col = 0; col < 17; col++) {
                Cell cell = board.getCells()[row][col];
                if (cell.isPossiblePosition()) {
                    cell.setPossiblePosition(false);
                }
            }
        }
        if (this.currentParticipant.validCells != null) {
            this.currentParticipant.validCells.clear();
        }
    }

    // if AI can finish the game
    public boolean endMoveAIPossible() {
        System.out.println(this.currentParticipant.retrieveAllValidMoves(board, dice));
        return true;
    }

    public boolean endMovePlayerPossible() {
        /*for (Participant participant : participants) {
            if (participant instanceof Player) {
                participant.retrieveAllValidMoves(board, dice);
                participant.getPawns()
            }
        }*/
        return false;
    }

    public boolean canCapturePlayerPawn() {
        return false;
    }

    public boolean winningPositionAI() {
        AtomicBoolean bool = new AtomicBoolean(true);
        currentParticipant.getPawns().sort((p1, p2) -> Integer.compare(p1.getY(), p2.getY()));
        int highestY = currentParticipant.getPawns().getFirst().getY();
        for (Participant participant : participants) {
            if (participant instanceof Player) {
                participant.getPawns().forEach(p -> {
                    if (p.getY() < highestY) {
                        bool.set(false);
                    }
                });
            }
        }
        return bool.get();
    }

    public void determineRandomMove(Move move) {
    }

    public void determineEndMove(Move move) {
    }
}