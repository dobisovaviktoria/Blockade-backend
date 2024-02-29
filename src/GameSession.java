import java.util.Scanner;

public class GameSession {

    Scanner keyboard = new Scanner(System.in);
    private Player player;

    public void createTable(){
    }
    public void viewLeaderBoard(){

    }
    public void checkValidMove(){

    }
    public void capture(){

    }
    public void end(){

    }

    public void load(){

    }
    public void updateBoard(){

    }
    public void updateLeaderboard(String playerId, boolean isWin) {
        Player player = players.get(playerId);
        if (player != null) {
            if (isWin) {
                player.incrementWins();
            } else {
                player.incrementLosses();
            }
        }
    }
    public void nextPlayer(){

    }

}
