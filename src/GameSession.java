import java.util.Objects;
import java.util.Scanner;

public class GameSession {
    Board board =  new Board();
    Scanner keyboard = new Scanner(System.in);
    private Player player;

    public void createTable(){
    }
    public void viewLeaderBoard(){

    }
    public void rollDice(){
        board.cells[13][2].setPosition(true);
    }
    public void checkValidMove(int steps, int row, int column, String direction) {
        if (steps == 0) {
            board.cells[row][column].setPosition(true);
        } else {
            if (row > 0 && !Objects.equals(direction, "down") && board.cells[row - 1][column].isCell()) {
                checkValidMove(steps - 1, row - 1, column, "up");
            }
            if (row < board.cells.length - 1 && !Objects.equals(direction, "up") && board.cells[row + 1][column].isCell()) {
                checkValidMove(steps - 1, row + 1, column, "down");
            }
            if (column > 0 && !Objects.equals(direction, "left") && board.cells[row][column - 1].isCell()) {
                checkValidMove(steps - 1, row, column - 1, "right");
            }
            if (column < board.cells[row].length - 1 && !Objects.equals(direction, "right") && board.cells[row][column + 1].isCell()) {
                checkValidMove(steps - 1, row, column + 1, "left");
            }
        }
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
        // TODO: fix
        //Player player = players.get(playerId);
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
