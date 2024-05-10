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

    /**
     * Sets the next participant in the list of participants.
     * If the current participant is not the last in the list, the next participant is the one after the current participant.
     * If the current participant is the last in the list, the next participant is the first participant in the list.
     */
    public void setNextParticipant() {
        // Get the index of the current participant in the list
        int indexOfPreviousParticipant = participants.indexOf(this.currentParticipant);
        // If the current participant is not the last in the list, set the next participant to the one after the current participant
        if (indexOfPreviousParticipant < participants.size() - 1) {
            this.currentParticipant = participants.get(indexOfPreviousParticipant + 1);
        } else {
            this.currentParticipant = participants.getFirst();
        }
    }

    /**
     * Retrieves the next participant in the list of participants.
     * If the current participant is not the last in the list, the next participant is the one after the current participant.
     * If the current participant is the last in the list, the next participant is the first participant in the list.
     *
     * @return The next participant in the list.
     */
    public Participant getNextParticipant() {
        // Get the index of the current participant in the list
        int indexOfPreviousParticipant = participants.indexOf(this.currentParticipant);
        // If the current participant is not the last in the list, set the next participant to the one after the current participant
        if (indexOfPreviousParticipant < participants.size() - 1) {
            return participants.get(indexOfPreviousParticipant + 1);
        } else {
            // If the current participant is the last in the list, set the next participant to the first participant in the list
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

    /**
     * Clears all valid cells by setting their possible position to false and clearing the list of valid cells.
     */
    public void clearValidCells() {
        // Iterate over all cells on the board
        for (int row = 0; row < 14; row++) {
            for (int col = 0; col < 17; col++) {
                Cell cell = board.getCells()[row][col];
                // If the cell is a possible position, mark it as not possible
                if (cell.isPossiblePosition()) {
                    cell.setPossiblePosition(false);
                }
            }
        }

        // Clear the list of valid cells if it exists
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

    /**
     * Checks if there is a possible move for the AI to reach the goal cell.
     *
     * @return true if there is a possible move to the goal cell, false otherwise
     */
    public boolean endMoveAIPossible() {
        // Retrieve all valid moves for the current AI participant
        Map<Pawn, List<Coordinate>> possibleMoves = this.currentParticipant.retrieveAllValidMoves(board, dice);

        // Define the goal cell location
        Coordinate goalCell = new Coordinate(0, 8); // goal always at 0, 8

        // Check if any of the possible moves contains the goal cell
        for (List<Coordinate> moves : possibleMoves.values()) {
            if (moves.contains(goalCell)) {
                return true;
            }
        }

        // No possible move to the goal cell
        return false;
    }

    /**
     * Checks if there is a possible move for any participant to reach the goal cell.
     *
     * @return true if there is a possible move to the goal cell, false otherwise
     */
    public boolean endMovePlayerPossible() {
        // Retrieve all possible moves for all other participants
        Map<Participant, Map<Integer, List<Coordinate>>> otherParticipantsMoves = getAllOtherParticipantsMoves();

        // Define the goal cell location
        Coordinate goalCell = new Coordinate(0, 8); // goal always at 0, 8

        // Check if any participant can reach the goal with any dice roll
        for (Map.Entry<Participant, Map<Integer, List<Coordinate>>> participantEntry : otherParticipantsMoves.entrySet()) {
            for (Map.Entry<Integer, List<Coordinate>> diceEntry : participantEntry.getValue().entrySet()) {
                if (diceEntry.getValue().contains(goalCell)) {
                    return true;
                }
            }
        }

        // No possible move to the goal cell
        return false;
    }

    /**
     * Checks if the current participant can capture any opponent's pawn by making a valid move.
     *
     * @return true if there is a capturing move, false otherwise
     */
    public boolean canCapturePlayerPawn() {
        // Retrieve all possible moves for the current participant
        Map<Pawn, List<Coordinate>> possibleMoves = this.currentParticipant.retrieveAllValidMoves(board, dice);

        // Collect the positions of opponent's pawns not on their starting positions
        Set<Coordinate> opponentPawnsPositions = new HashSet<>();
        for (Participant participant : participants) {
            if (participant != currentParticipant) { // Ensure we're only looking at opponents
                for (Pawn pawn : participant.getPawns()) {
                    if (!isPawnOnStartingPosition(pawn)) { // Check if the pawn is not on its starting position
                        opponentPawnsPositions.add(pawn.getPosition());
                    }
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


    /**
     * Determines if a pawn is on its starting position based on its color.
     * This method assumes that the pawn's color correlates to fixed start coordinates
     * specified in the {@link Colors} enum, which should provide methods to retrieve
     * these coordinates.
     *
     * @param pawn The pawn to check, expected to provide its current position and color.
     * @return true if the pawn is at its starting position, false otherwise.
     */
    private boolean isPawnOnStartingPosition(Pawn pawn) {
        Colors pawnColor = pawn.getColor(); // Retrieve the pawn's color as a Colors enum instance
        Coordinate startingPosition = new Coordinate(pawnColor.getStartX(), pawnColor.getStartY()); // Assuming Colors enum has getXStart() and getYStart() methods
        return pawn.getPosition().equals(startingPosition);
    }


    /**
     * Checks if the current participant can capture a blockade in the current game session.
     *
     * @return true if a move can capture a blockade, false otherwise
     */
    public boolean canCaptureBlockade() {
        // Get all possible moves for the current participant
        Map<Pawn, List<Coordinate>> possibleMoves = this.currentParticipant.retrieveAllValidMoves(board, dice);

        // Create a set of blockade positions
        Set<Coordinate> blockadePositions = new HashSet<>();
        for (Block blockade : board.getBlockades()) {
            blockadePositions.add(new Coordinate(blockade.getX(), blockade.getY()));
        }

        // Check if any move can capture a blockade
        for (List<Coordinate> moves : possibleMoves.values()) {
            for (Coordinate move : moves) {
                if (blockadePositions.contains(move)) {
                    return true; // Return true if a move can capture a blockade
                }
            }
        }

        return false; // Return false if no capturing moves are found
    }


    /**
     * Determines if the AI has a winning position.
     *
     * @return true if the AI has a winning position, false otherwise.
     */
    public boolean winningPositionAI() {
        // Initialize a boolean to keep track of the winning position
        AtomicBoolean bool = new AtomicBoolean(true);

        // Sort the pawns of the current participant by their y-coordinate
        currentParticipant.getPawns().sort((p1, p2) -> Integer.compare(p1.getY(), p2.getY()));

        // Get the y-coordinate of the pawn with the highest y-coordinate
        int highestY = currentParticipant.getPawns().getFirst().getY();

        // Iterate over all participants
        for (Participant participant : participants) {
            // Check if the participant is a player
            if (participant instanceof Player) {
                // Iterate over all pawns of the player
                participant.getPawns().forEach(p -> {
                    // Check if the y-coordinate of the pawn is less than the highest y-coordinate
                    if (p.getY() < highestY) {
                        // Set the boolean to false if a pawn is not in a winning position
                        bool.set(false);
                    }
                });
            }
        }

        // Return the value of the boolean
        return bool.get();
    }

    /**
     * Determines a random move for the current participant's Pawn.
     * It selects the Pawn with the highest Y coordinate and makes a valid move to get closer to the goal.
     * If no such move is possible, it will make any move that increases the Y coordinate.
     */
    public void determineRandomMove() {
        // Initialize variables to keep track of the Pawn and the valid move
        Pawn pawn = null;
        Coordinate highestMove = null;
        int maxYValue = 13;

        // Retrieve all valid moves for the current participant
        Map<Pawn, List<Coordinate>> validMoves = currentParticipant.retrieveAllValidMoves(board, dice);

        // Iterate through the valid moves to find the Pawn with the highest Y coordinate
        for (Map.Entry<Pawn, List<Coordinate>> entry : validMoves.entrySet()) {
            List<Coordinate> list = entry.getValue();
            for (Coordinate coordinate : list) {
                if (coordinate.getY() <= maxYValue) {
                    maxYValue = coordinate.getY();
                    pawn = entry.getKey();
                    highestMove = coordinate;
                }
            }
        }

        // Make the move
        board.getCells()[pawn.getY()][pawn.getX()].setIsOccupiedBy(null);
        board.getCells()[highestMove.getY()][highestMove.getX()].setIsOccupiedBy(pawn);
        pawn.setPosition(highestMove.getX(), highestMove.getY());
    }

    public void determineEndMove() {
        /* take the pawn  where validMove contains the goal cell: Coordinate goalCell = new Coordinate(0, 8); // goal always at 0, 8
        and just move it in goal.
         */
        Coordinate goalCoordinate = new Coordinate(0, 8);
        Map<Pawn, List<Coordinate>> validMoves = currentParticipant.retrieveAllValidMoves(board, dice);
        for (Map.Entry<Pawn, List<Coordinate>> entry : validMoves.entrySet()) {
            List<Coordinate> list = entry.getValue();
            if (list.contains(goalCoordinate)) {
                // make move to goad coordinate
                board.getCells()[goalCoordinate.getY()][goalCoordinate.getX()].setIsOccupiedBy(entry.getKey());
                board.getCells()[entry.getKey().getY()][entry.getKey().getX()].setIsOccupiedBy(null);
                entry.getKey().setPosition(goalCoordinate.getX(), goalCoordinate.getY());
                break;
            }
        }
    }


    /**
     * Blocks the player's winning move by capturing one of the current participant's pawns with a blockade
     * and placing it in front of the winning player's pawn.
     * If successful, returns true. Otherwise, returns false.
     *
     * @return boolean indicating whether the player's winning move was blocked
     */
    public boolean blockPlayerWinningMove() {
        // Retrieve all valid moves for the current participant's pawns
        Map<Pawn, List<Coordinate>> validMoves = currentParticipant.retrieveAllValidMoves(board, dice);

        // Iterate through each pawn and their valid moves
        for (Map.Entry<Pawn, List<Coordinate>> entry : validMoves.entrySet()) {
            List<Coordinate> list = entry.getValue();

            // Check if any of the valid moves contain a block
            for (Coordinate coordinate : list) {
                if (board.getCells()[coordinate.getY()][coordinate.getX()].getIsOccupiedBy() instanceof Block) {
                    // Capture the pawn by moving it to the block's position
                    board.getCells()[coordinate.getY()][coordinate.getX()].setIsOccupiedBy(entry.getKey());
                    board.getCells()[entry.getKey().getY()][entry.getKey().getX()].setIsOccupiedBy(null);
                    entry.getKey().setPosition(coordinate.getX(), coordinate.getY());

                    // Reposition the block
                    // Set the cell returned from possibleBlockingCell() to blocked
                    // Return true to indicate that the player's winning move was blocked
                    return true;
                }
            }
        }

        // Return false if no blockade was found to block the player's winning move
        return false;
    }


    /**
     * This method captures a pawn of another player if the current participant can capture it.
     * It iterates over the valid moves of the current participant and checks if any of the moves
     * capture an opponent's pawn. If a capture is found, it updates the board and returns true.
     *
     * @return true if a pawn is captured, false otherwise
     */
    public boolean capturePlayerPawn() {
        // Get all valid moves for the current participant
        Map<Pawn, List<Coordinate>> validMoves = currentParticipant.retrieveAllValidMoves(board, dice);

        // Iterate over the valid moves
        for (Map.Entry<Pawn, List<Coordinate>> entry : validMoves.entrySet()) {
            List<Coordinate> list = entry.getValue();

            // Iterate over the coordinates of the valid moves
            for (Coordinate coordinate : list) {
                // Check if the cell at the coordinate is occupied by a pawn
                if (board.getCells()[coordinate.getY()][coordinate.getX()].getIsOccupiedBy() instanceof Pawn) {
                    // Capture the pawn by updating the board
                    board.getCells()[coordinate.getY()][coordinate.getX()].setIsOccupiedBy(entry.getKey());
                    board.getCells()[entry.getKey().getY()][entry.getKey().getX()].setIsOccupiedBy(null);
                    entry.getKey().setPosition(coordinate.getX(), coordinate.getY());

                    // Send the captured pawn back to base
                    Pawn occupiedPawn = (Pawn) board.getCells()[coordinate.getY()][coordinate.getX()].getIsOccupiedBy();
                    occupiedPawn.setPosition(occupiedPawn.getStartX(), occupiedPawn.getStartY());

                    // Return true to indicate that a pawn was captured
                    return true;
                }
            }
        }

        // Return false if no pawn was captured
        return false;
    }

    /**
     * Captures a blockade by moving a pawn to the position of a block.
     * If successful, returns true. Otherwise, returns false.
     *
     * @return boolean indicating whether a blockade was captured
     */
    public boolean captureBlockade() {
        // Retrieve all valid moves for the current participant's pawns
        Map<Pawn, List<Coordinate>> validMoves = currentParticipant.retrieveAllValidMoves(board, dice);

        // Iterate through each pawn and their valid moves
        for (Map.Entry<Pawn, List<Coordinate>> entry : validMoves.entrySet()) {
            List<Coordinate> list = entry.getValue();

            // Check if any of the valid moves contain a block
            for (Coordinate coordinate : list) {
                if (board.getCells()[coordinate.getY()][coordinate.getX()].getIsOccupiedBy() instanceof Block) {
                    // Capture the pawn by moving it to the block's position
                    board.getCells()[coordinate.getY()][coordinate.getX()].setIsOccupiedBy(entry.getKey());
                    board.getCells()[entry.getKey().getY()][entry.getKey().getX()].setIsOccupiedBy(null);
                    entry.getKey().setPosition(coordinate.getX(), coordinate.getY());

                    // Reposition the block
                    // Set the cell returned from possibleBlockingCell() to blocked
                    // Return true to indicate that the player's winning move was blocked
                    return true;
                }
            }
        }

        // Return false if no blockade was found to capture
        return false;
    }
}