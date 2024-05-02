package be.kdg.Model;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class GameSession {
    private int id;
    private boolean gameOver = false;
    public String winner;
    private Board board = new Board();
    private Dice dice = new Dice();
    private boolean moveMade;
    private ArrayList<Participant> participants;
    public Participant currentParticipant;
    private int duration;
    private Piece currentPiece;

    public GameSession(ArrayList<Participant> participants) {
        this.participants = participants;
        this.currentParticipant = this.participants.getFirst();
        this.moveMade = false;
    }

    public GameSession(int id, int duration, String winner) {
        this.id = id;
        this.duration = duration;
        this.winner = winner;
        this.currentPiece = null;
    }

    public ArrayList<Participant> getPlayers() {
        return participants;
    }

    public void setPlayers(ArrayList<Participant> players) {
        this.participants = players;
    }

    public void setNextParticipant() {
        int indexOfPreviousParticipant = participants.indexOf(this.currentParticipant);
        if (indexOfPreviousParticipant < participants.size() - 1) {
            this.currentParticipant = participants.get(indexOfPreviousParticipant + 1);
        } else {
            this.currentParticipant = participants.getFirst();
        }
    }

    public Participant getNextParticipant() {
        int indexOfPreviousParticipant = participants.indexOf(this.currentParticipant);
        if (indexOfPreviousParticipant < participants.size() - 1) {
            return participants.get(indexOfPreviousParticipant + 1);
        } else {
            return participants.getFirst();
        }
    }

    public ArrayList<Participant> getParticipants() {
        return participants;
    }

    public Dice getDice() {
        return dice;
    }

    public Participant getCurrentParticipant() {
        return currentParticipant;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public String getWinner() {
        return winner;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public Piece getCurrentPiece() {
        return currentPiece;
    }

    public void setCurrentPiece(Piece currentPiece) {
        this.currentPiece = currentPiece;
    }

    public boolean isMoveMade() {
        return moveMade;
    }

    public void setMoveMade(boolean moveMade) {
        this.moveMade = moveMade;
    }

    public void clearValidCells() {
        for (int row = 0; row < 14; row++) {
            for (int col = 0; col < 17; col++) {
                Cell cell = board.getCells()[row][col];
                if (cell.isPossiblePosition()) {
                    cell.setPossiblePosition(false);
                }
            }
        }
        if (this.currentParticipant.validCells != null) {
            this.currentParticipant.validCells.clear();
        }
    }

    /**
     * Helper function to get all possible moves of all other players in the game
     */
    public Map<Participant, Map<Integer, List<Coordinate>>> getAllOtherParticipantsMoves() {
        Map<Participant, Map<Integer, List<Coordinate>>> allMoves = new HashMap<>();

        for (Participant participant : participants) {
            if (participant != currentParticipant) {  // Ensure not to include the current participant
                Map<Integer, List<Coordinate>> movesByDice = new HashMap<>();
                // Calculate all valid moves for dice values from 1 to 6
                for (int diceValue = 1; diceValue <= 6; diceValue++) {
                    Dice dice = new Dice(); // Create a new Dice instance for each value
                    dice.setValue(diceValue);
                    Map<Pawn, List<Coordinate>> participantMoves = participant.retrieveAllValidMoves(board, dice);
                    List<Coordinate> combinedMoves = new ArrayList<>();
                    for (Map.Entry<Pawn, List<Coordinate>> entry : participantMoves.entrySet()) {
                        combinedMoves.addAll(entry.getValue()); // Combine moves from all pawns
                    }
                    movesByDice.put(diceValue, new ArrayList<>(combinedMoves)); // Store combined moves for this dice value
                }
                allMoves.put(participant, movesByDice); // Store moves by participant
            }
        }
        return allMoves;
    }

    // if AI can finish the game
    public boolean endMoveAIPossible() {
        Map<Pawn, List<Coordinate>> possibleMoves = this.currentParticipant.retrieveAllValidMoves(board, dice);
        Coordinate goalCell = new Coordinate(0, 8); // goal always at 0, 8
        for (List<Coordinate> moves : possibleMoves.values()) {
            if (moves.contains(goalCell)) {
                return true;
            }
        }
        return false;
    }

    // can another player finish the game in his next throw
    public boolean endMovePlayerPossible() {
        Map<Participant, Map<Integer, List<Coordinate>>> otherParticipantsMoves = getAllOtherParticipantsMoves();
        Coordinate goalCell = new Coordinate(0, 8); // goal always at 0, 8
        // Check if any participant can reach the goal with any dice roll
        for (Map.Entry<Participant, Map<Integer, List<Coordinate>>> participantEntry : otherParticipantsMoves.entrySet()) {
            for (Map.Entry<Integer, List<Coordinate>> diceEntry : participantEntry.getValue().entrySet()) {
                if (diceEntry.getValue().contains(goalCell)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* move possibleMoves so all methods can access it. Instead of calling it multiple times. low priority right now though */
    public boolean canCapturePlayerPawn() {
        Map<Pawn, List<Coordinate>> possibleMoves = this.currentParticipant.retrieveAllValidMoves(board, dice);
        Set<Coordinate> opponentPawnsPositions = new HashSet<>();
        for (Participant participant : participants) {
            if (participant != currentParticipant) { // Ensure we're only looking at opponents
                for (Pawn pawn : participant.getPawns()) {
                    opponentPawnsPositions.add(pawn.getPosition());
                }
            }
        }
        // Check if any possible move intersects with any opponent pawn position
        for (List<Coordinate> moves : possibleMoves.values()) {
            for (Coordinate move : moves) {
                if (opponentPawnsPositions.contains(move)) {
                    return true; // Return true immediately if a capturing move is found
                }
            }
        }
        return false; // Return false if no capturing moves are found
    }

    // check if possible moves intersect with the coordinates of the blockades' coordinates
    public boolean canCaptureBlockade() {
        Map<Pawn, List<Coordinate>> possibleMoves = this.currentParticipant.retrieveAllValidMoves(board, dice);
        Set<Coordinate> blockadePositions = new HashSet<>();
        for (Block blockade : board.getBlockades()) {
            blockadePositions.add(new Coordinate(blockade.getX(), blockade.getY()));
        }
        for (List<Coordinate> moves : possibleMoves.values()) {
            for (Coordinate move : moves) {
                if (blockadePositions.contains(move)) {
                    return true; // Return true if a move can capture a blockade
                }
            }
        }
        return false; // Return false if no capturing moves are found
    }


    public boolean winningPositionAI() {
        AtomicBoolean bool = new AtomicBoolean(true);
        currentParticipant.getPawns().sort((p1, p2) -> Integer.compare(p1.getY(), p2.getY()));
        int highestY = currentParticipant.getPawns().getFirst().getY();
        for (Participant participant : participants) {
            if (participant instanceof Player) {
                participant.getPawns().forEach(p -> {
                    if (p.getY() < highestY) {
                        bool.set(false);
                    }
                });
            }
        }
        return bool.get();
    }

    public void determineRandomMove(Move move) {
        /* For this method take the Pawn of currentParticant with the highest getY() and move take the valid move that will bring it closest to the goal.
        or just any move that will increase the Y coordinate.
         */
        Pawn pawn = null;
        Coordinate highestMove = null;
        int maxYValue = Integer.MIN_VALUE;


        Map<Pawn, List<Coordinate>> validMoves = currentParticipant.retrieveAllValidMoves(board, dice);
        for (Map.Entry<Pawn, List<Coordinate>> entry : validMoves.entrySet()) {
            List<Coordinate> list = entry.getValue();
            for (Coordinate coordinate : list) {
                if (coordinate.getY() > maxYValue) {
                    maxYValue = coordinate.getY();
                    pawn = entry.getKey();
                    highestMove = coordinate;
                }
            }
        }
        // make the move
        board.getCells()[pawn.getY()][pawn.getX()].setIsOccupiedBy(null);
        board.getCells()[highestMove.getY()][highestMove.getX()].setIsOccupiedBy(pawn);
        pawn.setPosition(highestMove.getX(), highestMove.getY());

    }

    public void determineEndMove(Move move) {
        /* take the pawn  where validMove contains the goal cell: Coordinate goalCell = new Coordinate(0, 8); // goal always at 0, 8
        and just move it in goal.
         */
        Coordinate goalCoordinate = new Coordinate(0, 8);
        Map<Pawn, List<Coordinate>> validMoves = currentParticipant.retrieveAllValidMoves(board, dice);
        for (Map.Entry<Pawn, List<Coordinate>> entry : validMoves.entrySet()) {
            List<Coordinate> list = entry.getValue();
            if (list.contains(goalCoordinate)){
                // make move to goad coordinate
                board.getCells()[goalCoordinate.getY()][goalCoordinate.getX()].setIsOccupiedBy(entry.getKey());
                board.getCells()[entry.getKey().getY()][entry.getKey().getX()].setIsOccupiedBy(null);
                entry.getKey().setPosition(goalCoordinate.getX(), goalCoordinate.getY());
                break;
            }
        }
    }

    //TODO: IMPORTANT these moves need to return booleans for applyRules() of InferenceEngine class to work properly.
    // If it worked return true otherwise false.

    public boolean blockPlayerWinningMove(Move move) {
        /* For this method take one of currenParticipants pawns with a blockade in it's validMoves. capture that pawn and place it
        in front of the winning players' pawn. May not always work. Normally inferenceEngine should then fire a randomMove()
        */
        Map<Pawn, List<Coordinate>> validMoves = currentParticipant.retrieveAllValidMoves(board, dice);
        for (Map.Entry<Pawn, List<Coordinate>> entry : validMoves.entrySet()) {
            List<Coordinate> list = entry.getValue();
            for (Coordinate coordinate : list) {
                if (board.getCells()[coordinate.getY()][coordinate.getX()].getIsOccupiedBy() instanceof  Block){
                    board.getCells()[coordinate.getY()][coordinate.getX()].setIsOccupiedBy(entry.getKey());
                    board.getCells()[entry.getKey().getY()][entry.getKey().getX()].setIsOccupiedBy(null);
                    entry.getKey().setPosition(coordinate.getX(), coordinate.getY());
                    // reposition the block
                    // set the cell returned from  { possibleBlockingCell() } to blocked
                    return true;
                }
            }
        }
        return false;
    }

    // function to return a cell that when we put a block in it , we should block other player winning pawn.
    /* public Cell possibleBlockingCell(){
            return board.getCells()[y][x];
    }*/

    public boolean capturePlayerPawn(Move move) {
        /* For this method if currentParticipant can capture another player's pawn. then capture it.
        */
        Map<Pawn, List<Coordinate>> validMoves = currentParticipant.retrieveAllValidMoves(board, dice);
        for (Map.Entry<Pawn, List<Coordinate>> entry : validMoves.entrySet()) {
            List<Coordinate> list = entry.getValue();
            for (Coordinate coordinate: list){
                if (board.getCells()[coordinate.getY()][coordinate.getX()].getIsOccupiedBy() instanceof Pawn){
                    board.getCells()[coordinate.getY()][coordinate.getX()].setIsOccupiedBy(entry.getKey());
                    board.getCells()[entry.getKey().getY()][entry.getKey().getX()].setIsOccupiedBy(null);
                    entry.getKey().setPosition(coordinate.getX(), coordinate.getY());

                    // send occupied pawn back to base
                    Pawn occupiedPawn = (Pawn) board.getCells()[coordinate.getY()][coordinate.getX()].getIsOccupiedBy();
                    occupiedPawn.setPosition(occupiedPawn.getStartX(), occupiedPawn.getStartY());
                    return true;
                }
            }
        }
        return false;
    }

    public boolean captureBlockade(Move move) {
        /* very similar to blockPlayerWinningMove() any random spot is fine actually */
        Map<Pawn, List<Coordinate>> validMoves = currentParticipant.retrieveAllValidMoves(board, dice);
        for (Map.Entry<Pawn, List<Coordinate>> entry : validMoves.entrySet()) {
            List<Coordinate> list = entry.getValue();
            for (Coordinate coordinate : list) {
                if (board.getCells()[coordinate.getY()][coordinate.getX()].getIsOccupiedBy() instanceof  Block){
                    board.getCells()[coordinate.getY()][coordinate.getX()].setIsOccupiedBy(entry.getKey());
                    board.getCells()[entry.getKey().getY()][entry.getKey().getX()].setIsOccupiedBy(null);
                    entry.getKey().setPosition(coordinate.getX(), coordinate.getY());
                    // reposition the block
                    // set random cell to blocked here
                    return true;
                }
            }
        }
        return false;
    }
}