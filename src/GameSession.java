import java.util.LinkedList;
import java.util.Objects;

public class GameSession {
    public Board board = new Board();
    private Dice dice = new Dice();
    private LinkedList<Participant> players;

    public GameSession(LinkedList<Participant> players) {
        this.players = players;
    }

    public LinkedList<Participant> getPlayers() {
        return players;
    }

    public void setPlayers(LinkedList<Participant> players) {
        this.players = players;
    }

    public void createTable() {
    }

    public void viewLeaderBoard() {
    }

    public int rollDice() {
        dice.rollDice();
        return dice.getValue();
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

    public void capture() {

    }

    public void end() {

    }

    public void load() {

    }

    public void updateBoard() {

    }

    public void nextPlayer() {

    }
}