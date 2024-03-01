public class Player extends Participant {

    private int wins;
    private int loses;

    public Player(String name, Color color) {
        super(name, color);
    }

    public int getWins() {
        return wins;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public int getLoses() {
        return loses;
    }

    public void setLoses(int loses) {
        this.loses = loses;
    }
}


