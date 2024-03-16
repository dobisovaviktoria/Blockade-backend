package be.kdg.View.LeaderboardView;

public class PlayerViewModel {
    private String name;
    private int score;

    public PlayerViewModel(String name, String score) {
        this.name = name;
        this.score = Integer.parseInt(score);
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }
}


