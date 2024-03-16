package be.kdg.Model;

import java.util.*;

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
        // check the leaderboard
    }

    public void startGameLoop() {
        while (!gameOver) {
            for (Participant player : getPlayers()) {
                if (player instanceof AIOpponent) {
                    player.turn(dice);
                    //player.movePawn();
                    // let rule based system handle deciding what pawn to move where
                } else {
                    player.turn(dice);
                    System.out.println("pawn id to move");
                    Scanner scanner = new Scanner(System.in);
                    int id = scanner.nextInt();
                    player.movePawn(id, board, dice);
                }
            }
        }
    }

    public void updateBoard() {

    }


    public Board getBoard() {
        return board;
    }
}