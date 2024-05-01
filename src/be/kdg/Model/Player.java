package be.kdg.Model;

public class Player extends Participant {

    private int wins;
    private int losses;
    private float numberOfMoves;

    public Player(String name, Colors colors) {
        super(name, colors);
    }

    public Player(String name){super(name);}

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

    public float getNumberOfMoves() {
        return numberOfMoves;
    }

    public void setNumberOfMoves(float numberOfMoves) {
        this.numberOfMoves = numberOfMoves;
    }
}


