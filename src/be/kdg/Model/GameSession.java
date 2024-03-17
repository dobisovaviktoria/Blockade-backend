package be.kdg.Model;

import java.util.*;

public class GameSession {
    private boolean gameOver = false;
    private Board board = new Board();
    private Dice dice = new Dice();
    private ArrayList<Participant> players;
    private Player currentPlayer;
    List<Coordinate> validCells;
    private int whichPlayer = 0;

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
//        while (!gameOver) {
            Participant player = getPlayers().get(whichPlayer);
            if (player instanceof AIOpponent) {
                player.turn(dice);
                //player.movePawn();
                // let rule based system handle deciding what pawn to move where
            } else {
                if (validCells != null){
                    validCells.clear();
                }
                currentPlayer = (Player) player;
                player.turn(dice);
//              System.out.println("pawn id to move");
//              Scanner scanner = new Scanner(System.in);
//              int id = scanner.nextInt();
                player.movePawn(1, board, dice);
                validCells = player.getValidCells();
                if (whichPlayer < getPlayers().size()-1){
                    whichPlayer++;
                } else {
                    whichPlayer = 0;
                }
                }
            }
//    }

    public void updateBoard() {

    }


    public Board getBoard() {
        return board;
    }

    public List<Coordinate> getValidCells() {
        return validCells;
    }

    public Dice getDice() {
        return dice;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }


}