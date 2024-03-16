package Model;

import java.util.*;

public class GameSession {
    private ArrayList<Coordinate> validCellToMoveTo = new ArrayList<>();
    private boolean gameOver = false;
    private Board board = new Board();
    private Dice dice = new Dice();
    private ArrayList<Participant> players;

    public GameSession(ArrayList<Participant> players) {
        this.players = players;
    }

    public ArrayList<Participant> getPlayers() {
        return players;
    }

    public void setPlayers(ArrayList<Participant> players) {
        this.players = players;
    }

    public void createTable() {
    }

    public void viewLeaderBoard() {
    }


    private void setValidCellToMoveTo(int steps, int row, int column, String direction) {
        if (steps == 0) {
            validCellToMoveTo.add(new Coordinate(column, row));
        } else {
            if (row > 0 && !Objects.equals(direction, "down") && board.cells[row - 1][column].isCell()) {
                setValidCellToMoveTo(steps - 1, row - 1, column, "up");
            }
            if (row < board.cells.length - 1 && !Objects.equals(direction, "up") && board.cells[row + 1][column].isCell()) {
                setValidCellToMoveTo(steps - 1, row + 1, column, "down");
            }
            if (column > 0 && !Objects.equals(direction, "left") && board.cells[row][column - 1].isCell()) {
                setValidCellToMoveTo(steps - 1, row, column - 1, "right");
            }
            if (column < board.cells[row].length - 1 && !Objects.equals(direction, "right") && board.cells[row][column + 1].isCell()) {
                setValidCellToMoveTo(steps - 1, row, column + 1, "left");
            }
        }
    }
    private ArrayList<Coordinate> getValidCellToMoveTo(){
        return this.validCellToMoveTo;
    }
    public void startGameLoop() {
        Scanner scanner = new Scanner(System.in);
        while (!gameOver) {
            for (Participant player : getPlayers()) {
                if (player instanceof AIOpponent) {
                    dice.rollDice();
                    System.out.println("dice rolled " + dice.getValue() + " for " + player.getName());
                    // let rule based system handle deciding what pawn to move where
                } else {
                    System.out.println(player.getName()+ " turn");
                    System.out.println("enter roll ");
                    String input = scanner.nextLine();
                    dice.rollDice();
                    System.out.println("dice rolled " + dice.getValue() + " for " + player.getName());
                    setValidCellToMoveTo(dice.getValue(), player.getPawns().get(1).getY(), player.getPawns().get(1).getX(), null);
                    System.out.println(validCellToMoveTo);
                    while (true){
                        System.out.println("x= ");
                        int column = Integer.parseInt(scanner.nextLine());
                        System.out.println("y= ");
                        int row = Integer.parseInt(scanner.nextLine());
                        Coordinate futurePosition = new Coordinate(column, row);
                        if (validCellToMoveTo.contains(futurePosition)){
                            player.getPawns().get(1).setPosition(futurePosition.getX(), futurePosition.getY());
                            board.cells[row][column].setOccupied(true);
                            System.out.println(board);
                            board.cells[row][column].setOccupied(false);
                            validCellToMoveTo.clear();
                            break;
                        }else {
                            System.out.println("wrong move");
                        }
                    }
                    // later , use movePawn method to handle more situations
                }
            }
        }
    }


/*    public void movePawn(Pawn pawn, Cell futurePosition) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter x:");
            
        System.out.print("enter y:");
        if (futurePosition.getIsOccupiedBy() == null) {
            //pawn.setX(futurePosition.getX());
            //pawn.setY();
        } else {
            if (futurePosition.getIsOccupiedBy() instanceof Pawn)   {
                capture();
            }
        }
    }*/

    public void updateBoard() {

    }


    public Board getBoard() {
        return board;
    }
}