package be.kdg.View.GameScreen;

import be.kdg.Model.*;
import be.kdg.Model.RuleBasedSystem.InferenceEngine;
import be.kdg.View.InstructionsScreen.InstructionsPresenter;
import be.kdg.View.InstructionsScreen.InstructionsView;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import be.kdg.View.WinnerScreen.WinnerScreenPresenter;
import be.kdg.View.WinnerScreen.WinnerScreenView;
import be.kdg.database.DBOperations;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.image.Image;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

import java.util.Random;

import static be.kdg.Model.Board.cells;

public class GamePresenter {
    private BoardView boardView;
    private Dice dice;
    private Board board;
    private GameSession gameSession;
    private InferenceEngine inferenceEngine;
    private Timer gametimer;
    private Timer oneMoveTimer;

    public GamePresenter(BoardView view, GameSession gameSession, Dice dice, Board board) {
        this.gameSession = gameSession;
        this.dice = dice;
        this.board = board;
        this.boardView = view;
        this.gametimer = new Timer();
        gametimer.start();
        inferenceEngine = new InferenceEngine();
        addEventHandlers();
    }

    public void addEventHandlers() {
        boardView.getGoBackButton().setOnAction(e -> {
            StartScreenView startScreenView = new StartScreenView();
            boardView.getScene().setRoot(startScreenView);
            StartScreenPresenter startScreenPresenter = new StartScreenPresenter(startScreenView);
            startScreenView.getScene().getWindow();
        });
        boardView.getRules().setOnAction(e -> {
            InstructionsView instructionsView = new InstructionsView();
            boardView.getScene().setRoot(instructionsView);
            InstructionsPresenter instructionsPresenter = new InstructionsPresenter(instructionsView, gameSession, boardView);
            instructionsView.getScene().getWindow();
        });

        // Set up the event handler for the Roll button
        boardView.getRollButton().setOnAction(e -> {
            Player currentPlayer = (Player) gameSession.currentParticipant;
            currentPlayer.setNumberOfMoves(currentPlayer.getNumberOfMoves() + 1);
            Timeline stopTimeline = getTimeline();
            stopTimeline.play();

            oneMoveTimer = new Timer();
            oneMoveTimer.start();

            boardView.availablePawns((Player) gameSession.getCurrentParticipant());
            handleRollButtonClick();
        });

        // Check if the current participant is an AI and trigger their turn
        handleNextAIParticipant();
    }

    /**
     * Check if the game is over and update the game session accordingly.
     */
    private void gameOver() {
        if (cells[0][8].getIsOccupiedBy() != null) {
            gameSession.setDuration((int) gametimer.capture());
            gameSession.setGameOver(true);
            gameSession.setWinner(cells[0][8].getIsOccupiedBy().getColor().toString());

            for (Participant participant : gameSession.getPlayers()) {
                if (!(participant instanceof AIOpponent)){
                    Player player = (Player) participant;
                    if (!player.getColor().toString().equalsIgnoreCase(gameSession.getWinner())) {
                        player.setLosses(player.getLosses() + 1);
                    } else {
                        player.setWins(player.getWins() + 1);
                    }
                }
            }

            for (be.kdg.Model.Colors color : be.kdg.Model.Colors.values()) {
                if (color.toString().equalsIgnoreCase(gameSession.getWinner())) {
                    for (Participant participant : gameSession.getPlayers()) {
                        if (participant.getColor().equals(color) && !(participant instanceof AIOpponent)) {
                            DBOperations.insertGame((Player) participant, gameSession);
                        }
                    }
                }
            }
            for (Participant participant : gameSession.getPlayers()) {
                if (!(participant instanceof AIOpponent)){
                    DBOperations.insertPlayer((Player) participant);
                }
            }


            WinnerScreenView winnerScreenView = new WinnerScreenView();
            boardView.getScene().setRoot(winnerScreenView);
            WinnerScreenPresenter winnerScreenPresenter = new WinnerScreenPresenter(winnerScreenView, gameSession);
            winnerScreenView.getScene().getWindow();
        }
    }


    /**
     * Handles the click event of the "Roll" button.
     */
    public void handleRollButtonClick() {
        System.out.println("Current Participant is " + gameSession.getCurrentParticipant());
        // Handle the "Roll" button click event for human player
        gameSession.currentParticipant.turn(dice);
        gameSession.getDice().setRolled(true);
        getTimeline();
        getPawnsOutOFHouse();
        movePieceOnBoard();

        System.out.println("Next participant is AI : " + (gameSession.getNextParticipant() instanceof AIOpponent));
        // Check if the next participant is an AI and trigger their turn

    }

    /**
     * Handles the next AI participant turn if the current participant is an AI opponent.
     */
    public void handleNextAIParticipant() {
        if (gameSession.getCurrentParticipant() instanceof AIOpponent) {
            AIMakeMove();
            refreshBoard();
            gameOver();
        }
    }

    /**
     * Handles the AI's turn by automatically rolling the dice and applying the rules.
     */
    public void AIMakeMove() {
        System.out.println("AI's turn. Automatically rolling the dice...");
        gameSession.currentParticipant.turn(dice);
        getTimeline();
        System.out.println(gameSession.currentParticipant + " rolled " + dice.getValue());
        inferenceEngine.determineFacts(gameSession);
        inferenceEngine.applyRules(gameSession);
        board.collectBlocks();
        gameSession.setNextParticipant();
    }


    /**
     * Retrieves the pawn house based on the current player's color and sets a mouse click event handler.
     * When a pawn is clicked, it moves the pawn to the next available cell on the board, refreshes the board,
     * updates the current piece, and checks for game over.
     */
    private void getPawnsOutOFHouse() {
        VBox pawnHouse;
        if (gameSession.getCurrentParticipant().getColor().toString().equalsIgnoreCase("red")) {
            pawnHouse = boardView.getRedPawns();
        } else if (gameSession.getCurrentParticipant().getColor().toString().equalsIgnoreCase("yellow")) {
            pawnHouse = boardView.getYellowPawn();
        } else if (gameSession.getCurrentParticipant().getColor().toString().equalsIgnoreCase("green")) {
            pawnHouse = boardView.getGreenPawn();
        } else {
            pawnHouse = boardView.getBluePawn();
        }

        pawnHouse.setOnMouseClicked(event -> {
            refreshBoard();
            int whichPawn = -1;
            for (int i = 0; i < gameSession.getCurrentParticipant().getPawns().size(); i++) {
                if (gameSession.getCurrentParticipant().getPawns().get(i).getY() == gameSession.getCurrentParticipant().getColor().getStartY()) {
                    gameSession.setCurrentPiece(gameSession.getCurrentParticipant().getPawns().get(i));
                    whichPawn = i;
                    break;
                }
            }
            if (gameSession.getCurrentPiece() != null) {
                // we keep track of last pawn clicked
                gameSession.getCurrentParticipant().movePawn((Pawn) gameSession.getCurrentPiece(), board, dice);
                System.out.println(board);
                refreshBoard();
            }

            DBOperations.insertMove((Player) gameSession.getCurrentParticipant(), gameSession, oneMoveTimer.capture());

        });
    }

    /**
     * This method sets an event handler for mouse clicks on the board.
     * When a mouse click event occurs, it checks the clicked cell and the current piece to determine the next move.
     * If the clicked cell is empty and a possible position, the current piece is moved to the cell.
     * If the clicked cell contains a block and is a possible position, the current piece is moved to the cell and the block is set as the new current piece.
     * If the clicked cell contains a pawn and is a possible position, the current piece is moved to the cell and the pawn is handled accordingly.
     * If the clicked cell contains a pawn that belongs to the current participant and the dice has been rolled, the current pawn is set and the board is refreshed.
     * After each move, the move is inserted into the database and the game is checked for end.
     */
    private void movePieceOnBoard() {
        boardView.setOnMouseClicked(event -> {
            try {
                Circle circle = (Circle) event.getTarget();
                int y = GridPane.getRowIndex(circle);
                int x = GridPane.getColumnIndex(circle);

                Cell clickedCell = board.getCells()[y][x];
                Piece currentPiece = gameSession.getCurrentPiece();

                if (clickedCell.getIsOccupiedBy() == null && clickedCell.isPossiblePosition()) {
                    movePieceToEmptyCell(currentPiece, x, y);
                    finalizeMove();
                    handleNextAIParticipant();
                } else if (clickedCell.getIsOccupiedBy() instanceof Block && clickedCell.isPossiblePosition()) {
                    movePawnAndHandleBlock(currentPiece, x, y);
                } else if (clickedCell.getIsOccupiedBy() instanceof Pawn && clickedCell.isPossiblePosition()) {
                    movePawnAndHandleOccupiedPawn(currentPiece, x, y);
                    finalizeMove();
                    handleNextAIParticipant();
                } else if (clickedCell.getIsOccupiedBy() instanceof Pawn &&
                        gameSession.currentParticipant.hasPawn((Pawn) clickedCell.getIsOccupiedBy()) &&
                        gameSession.getDice().isRolled()
                ) {
                    setCurrentPawnAndRefreshBoard(clickedCell);
                    DBOperations.insertMove((Player) gameSession.getCurrentParticipant(), gameSession, oneMoveTimer.capture());
                }



            } catch (Exception ignored) {

            }

        });
    }

    private void finalizeMove() {
        gameSession.clearValidCells();
        refreshBoard();
        gameOver();
        gameSession.setNextParticipant();
        gameSession.getDice().setRolled(false);
    }

    /**
     * Moves the current piece to an empty cell on the board.
     * Updates the position of the current piece and refreshes the board accordingly.
     * Sets the next participant in the game session and handles AI participant moves if a move was made.
     * Resets the dice roll status and marks a move as made in the game session.
     * If a move has been made, triggers the next AI participant's turn.
     *
     * @param currentPiece The piece to be moved.
     * @param selectedX The x-coordinate of the new position.
     * @param selectedY The y-coordinate of the new position.
     */

    private void movePieceToEmptyCell(Piece currentPiece, int selectedX, int selectedY) {

        int currentPieceY = currentPiece.getY();
        int currentPieceX = currentPiece.getX();

        if (currentPiece instanceof Pawn){
            cells[currentPieceY][currentPieceX].setIsOccupiedBy(null);
            cells[selectedY][selectedX].setIsOccupiedBy(currentPiece);
            currentPiece.setPosition(selectedX, selectedY);
        }else {
            cells[selectedY][selectedX].setIsOccupiedBy(currentPiece);
            currentPiece.setPosition(selectedX, selectedY);
        }

    }

    /**
     * Moves the current piece to an empty cell on the board and handles an occupied pawn.
     * If the cell is occupied by a pawn, the pawn is sent back to its starting position.
     *
     * @param currentPiece The piece to be moved.
     * @param selectedX  The x-coordinate of the new position.
     * @param selectedY  The y-coordinate of the new position.
     */
    private void movePawnAndHandleOccupiedPawn(Piece currentPiece, int selectedX, int selectedY) {
        Pawn occupiedPawn = (Pawn) board.getCells()[selectedY][selectedX].getIsOccupiedBy();
        movePieceToEmptyCell(currentPiece, selectedX, selectedY);
        // send back the occupied pawn to it's starting position
        occupiedPawn.setX(occupiedPawn.getStartX());
        occupiedPawn.setY(occupiedPawn.getStartY());
    }

    /**
     * Moves the current piece to an empty cell on the board and handles a block.
     * If the cell is occupied by a block, the block becomes the new current piece.
     * All empty cells are marked as possible positions.
     *
     * @param currentPiece The piece to be moved.
     * @param selectedX The x-coordinate of the new position.
     * @param selectedY The y-coordinate of the new position.
     */
    private void movePawnAndHandleBlock(Piece currentPiece, int selectedX, int selectedY) {

        Block block = (Block) board.getCells()[selectedY][selectedX].getIsOccupiedBy();

        int currentPieceY = currentPiece.getY();
        int currentPieceX = currentPiece.getX();

        cells[currentPieceY][currentPieceX].setIsOccupiedBy(null);
        cells[selectedY][selectedX].setIsOccupiedBy(currentPiece);
        currentPiece.setPosition(selectedX, selectedY);

        gameSession.setCurrentPiece(block);

        for (int row = 1; row < 13; row++) {
            for (int col = 0; col < 17; col++) {
                Cell cell = board.getCells()[row][col];
                if (cell.getIsOccupiedBy() == null) {
                    cell.setPossiblePosition(true);
                }
            }
        }

        refreshBoard();
    }

    private void setCurrentPawnAndRefreshBoard(Cell clickedCell) {
        gameSession.setCurrentPiece(clickedCell.getIsOccupiedBy());
        gameSession.getCurrentParticipant().movePawn((Pawn) gameSession.getCurrentPiece(), board, dice);
        refreshBoard();
    }


    /**
     * This function refreshes the game board by removing unnecessary elements,
     * re-initializing the board and the pawns, and re-initializing the button box.
     */
    private void refreshBoard() {
        boardView.getChildren().removeIf(node -> node instanceof Circle);
        boardView.initialiseBoard();
        boardView.getChildren().removeIf(node -> node instanceof VBox);
        calculatingPawns();
        boardView.initialisePawns(boardView.getTotalPawnsArray());
        boardView.intialiseButtonBox();
    }

    /**
     * This method calculates the total number of pawns for each player and updates the board view accordingly.
     * It iterates over each player, checks their color, and then iterates over their pawns to count the number of pawns
     * that are not at their starting position. The total number of pawns is then passed to the board view to update the
     * corresponding array.
     */
    private void calculatingPawns() {
        for (int i = 0; i < gameSession.getPlayers().size(); i++) {
            String colour = gameSession.getPlayers().get(i).getColor().toString();
            int totalPawn = 5;
            if (colour.equalsIgnoreCase("red")) {
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != be.kdg.Model.Colors.RED.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != be.kdg.Model.Colors.RED.getStartY()) {
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(0, totalPawn);
            } else if (colour.equalsIgnoreCase("green")) {
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != be.kdg.Model.Colors.GREEN.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != be.kdg.Model.Colors.GREEN.getStartY()) {
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(1, totalPawn);
            } else if (colour.equalsIgnoreCase("yellow")) {
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != be.kdg.Model.Colors.YELLOW.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != be.kdg.Model.Colors.YELLOW.getStartY()) {
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(2, totalPawn);
            } else {
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != be.kdg.Model.Colors.BLUE.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != be.kdg.Model.Colors.BLUE.getStartY()) {
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(3, totalPawn);
            }
        }


    }

    /**
     * Returns a timeline that changes the image of the die on the boardView every 0.15 seconds.
     * The timeline is infinite and starts playing immediately. After 1 second, the timeline stops
     * and the image of the die is set to the final value of the dice.
     *
     * @return The timeline for changing the die image.
     */
    private Timeline getTimeline() {
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(0.15), event -> {
            Random random = new Random();
            int value = random.nextInt(6) + 1;
            boardView.getDie().setImage(new Image("/img/dice/die" + value + ".jpg"));
        }));
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();

        // Stop automatic image switching after 5 seconds
        Timeline stopTimeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            timeline.stop();
            int finalValue = gameSession.getDice().getValue();
            boardView.getDie().setImage(new Image("/img/dice/die" + finalValue + ".jpg"));
        }));
        stopTimeline.play(); // Play the stop timeline immediately

        return timeline; // Return the original timeline
    }

    BoardView getBoardView() {
        return boardView;
    }

    public GameSession getGameSession() {
        return gameSession;
    }

}
