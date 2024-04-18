package be.kdg.Model;

public class Player extends Participant {

    private int wins;
    private int losses;
    private int numberOfMoves;

    public Player(String name, Color color) {
        super(name, color);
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

    public int getNumberOfMoves() {
        return numberOfMoves;
    }

    public void setNumberOfMoves(int numberOfMoves) {
        this.numberOfMoves = numberOfMoves;
    }
}


