package be.kdg;

import be.kdg.Model.Player;

import java.util.HashMap;
import java.util.Map;

public class Leaderboard {
    private static Map<Integer, Player> players;

    public Leaderboard() {
        players = new HashMap<>();
    }

    public void addPlayer(Player player) {
        players.put(player.getId(), player);
    }

    public static Map<Integer, Player> getPlayers() {
        return players;
    }

    public static int getTimesWon(String playerId) {
        //Returns the number of wins associated with that player using the getWins() method of the be.kdg.Model.Player class.
        // If the player is not found (i.e., player == null), it returns 0.
        Player player = players.get(playerId);
        return (player != null) ? player.getWins() : 0;
    }

    public int getTimesLost(String playerId) {
        Player player = players.get(playerId);
        //Returns the number of losses associated with that player using the getLosses() method of the be.kdg.Model.Player class.
        // If the player is not found (i.e., player == null), it returns 0.
        return (player != null) ? player.getLosses() : 0;
    }


    public void displayLeaderboard() {
        System.out.println("be.kdg.Leaderboard:");
        System.out.println("Rank\nID\nWins\nLosses");
        int rank = 1;
        for (Player player : players.values()) {
            System.out.println(rank + "\t" + player.getId() + "\t" + player.getWins() + "\t" + player.getLosses());
            rank++;
        }
    }
}