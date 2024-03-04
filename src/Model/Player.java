package Model;

import Model.Participant;

public class Player extends Participant {

    private int wins;
    private int losses;

    public Player(String name, Color color) {
        super(name, color);
    }

    public int getWins() {
        return wins;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public int getLosses() {
        return losses;
    }

    public void setLosses(int losses) {
        this.losses = losses;
    }
}


