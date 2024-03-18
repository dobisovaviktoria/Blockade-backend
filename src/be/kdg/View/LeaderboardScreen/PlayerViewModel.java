package be.kdg.View.LeaderboardScreen;

public class PlayerViewModel {
    private String name;
    private int score;

    public PlayerViewModel(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }
}



