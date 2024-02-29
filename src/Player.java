import java.util.LinkedList;

public class Player {
    private String name;
    private String id;
    private int numberOfWins;
    private boolean AI;
    private int matchesPlayed;
    private int wins;
    private int losses;
    private String color;
    //inherits from pawn/piece
    private LinkedList<Pawn> pawn = new LinkedList<>();

    // getters & setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getNumberOfWins() {
        return numberOfWins;
    }

    public void setNumberOfWins(int numberOfWins) {
        this.numberOfWins = numberOfWins;
    }

    public boolean isAI() {
        return AI;
    }

    public void setAI(boolean AI) {
        this.AI = AI;
    }

    public int getMatchesPlayed() {
        return matchesPlayed;
    }

    public void setMatchesPlayed(int matchesPlayed) {
        this.matchesPlayed = matchesPlayed;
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

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public LinkedList<Pawn> getPawn() {
        return pawn;
    }

    public void setPawn(LinkedList<Pawn> pawn) {
        this.pawn = pawn;
    }

    // Increment wins
    public void incrementWins() {
        wins++;
    }

    // Increment losses
    public void incrementLosses() {
        losses++;
    }


    //methods

    public void makeMove(){
    }
    public void Capture(){
    }
    public void rollDice(){
    }

    @Override
    public String
    toString() {
        return "Player{" +
                "name='" + name + '\'' +
                ", id='" + id + '\'' +
                ", numberOfWins=" + numberOfWins +
                ", AI=" + AI +
                ", matchesPlayed=" + matchesPlayed +
                ", wins=" + wins +
                ", losses=" + losses +
                ", color='" + color + '\'' +
                ", pawn=" + pawn +
                '}';
    }
}
