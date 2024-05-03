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
        System.out.println(gameSession.getParticipants());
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
            currentPlayer.setNumberOfMoves(currentPlayer.getNumberOfMoves()+1);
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

    private void gameOver(){
        if (cells[0][8].getIsOccupiedBy() != null) {
            gameSession.setDuration((int) gametimer.capture());
            gameSession.setGameOver(true);
            gameSession.setWinner(cells[0][8].getIsOccupiedBy().getColor().toString());

            for (Participant participant: gameSession.getPlayers()) {
                Player player = (Player) participant;
                if (!player.getColor().toString().equalsIgnoreCase(gameSession.getWinner())){
                    player.setLosses(player.getLosses()+1);
                } else {
                    player.setWins(player.getWins()+1);
                }
            }

            for (be.kdg.Model.Colors color: be.kdg.Model.Colors.values()) {
                if (color.toString().equalsIgnoreCase(gameSession.getWinner())){
                    for (Participant participant:gameSession.getPlayers()) {
                        if (participant.getColor().equals(color)){
                            DBOperations.insertGame((Player) participant, gameSession);
                        }
                    }
                }
            }
            for (Participant participant: gameSession.getPlayers()) {
                DBOperations.insertPlayer((Player) participant);
            }


            WinnerScreenView winnerScreenView = new WinnerScreenView();
            boardView.getScene().setRoot(winnerScreenView);
            WinnerScreenPresenter winnerScreenPresenter = new WinnerScreenPresenter(winnerScreenView,gameSession);
            winnerScreenView.getScene().getWindow();
        }
    }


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

    public void handleNextAIParticipant() {
        if (gameSession.getCurrentParticipant() instanceof AIOpponent) {
            AIMakeMove();
            refreshBoard();
        }
    }

    public void AIMakeMove() {
        System.out.println("AI's turn. Automatically rolling the dice...");
        gameSession.currentParticipant.turn(dice);
        getTimeline();
        System.out.println(gameSession.currentParticipant + " rolled " + dice.getValue());
        inferenceEngine.determineFacts(gameSession);
        inferenceEngine.applyRules(gameSession);
        gameSession.setNextParticipant();
    }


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
            gameOver();

        });
    }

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
                } else if (clickedCell.getIsOccupiedBy() instanceof Block && clickedCell.isPossiblePosition()) {
                    movePawnAndHandleBlock(currentPiece, x, y);
                } else if (clickedCell.getIsOccupiedBy() instanceof Pawn && clickedCell.isPossiblePosition()) {
                    movePawnAndHandleOccupiedPawn(currentPiece, x, y);
                } else if (clickedCell.getIsOccupiedBy() instanceof Pawn &&
                        gameSession.currentParticipant.hasPawn((Pawn) clickedCell.getIsOccupiedBy()) &&
                        gameSession.getDice().isRolled()
                ) {
                    setCurrentPawnAndRefreshBoard(clickedCell);
                }

                DBOperations.insertMove((Player) gameSession.getCurrentParticipant(), gameSession, oneMoveTimer.capture());
                gameOver();

            } catch (Exception ignored) {

            }

        });
    }

    private void movePieceToEmptyCell(Piece currentPiece, int x, int y) {
        int oldY = currentPiece.getY();
        int oldX = currentPiece.getX();
        cells[oldY][oldX].setIsOccupiedBy(null);
        cells[y][x].setIsOccupiedBy(currentPiece);
        currentPiece.setPosition(x, y);
        gameSession.clearValidCells();
        refreshBoard();
        gameSession.setNextParticipant();
        gameSession.getDice().setRolled(false);
        gameSession.setMoveMade(true);
        if (gameSession.isMoveMade()) {
            handleNextAIParticipant();
        }
    }

    private void movePawnAndHandleOccupiedPawn(Piece currentPiece, int x, int y) {
        Pawn pawn = (Pawn) board.getCells()[y][x].getIsOccupiedBy();
        movePieceToEmptyCell(currentPiece, x, y);
        // send back the occupied pawn to it's starting position
        pawn.setX(pawn.getStartX());
        pawn.setY(pawn.getStartY());
        refreshBoard();
        gameSession.setNextParticipant();
        gameSession.getDice().setRolled(false);
        gameSession.setMoveMade(true);
        gameSession.setNextParticipant();
        if (gameSession.isMoveMade()) {
            handleNextAIParticipant();
        }
    }

    private void movePawnAndHandleBlock(Piece currentPiece, int x, int y) {
        Block block = (Block) board.getCells()[y][x].getIsOccupiedBy();
        movePieceToEmptyCell(currentPiece, x, y);
        gameSession.setCurrentPiece(block);
        for (int row = 0; row < 13; row++) {
            for (int col = 0; col < 17; col++) {
                Cell cell = board.getCells()[row][col];
                if (cell.getIsOccupiedBy() == null) {
                    cell.setPossiblePosition(true);
                }
            }
        }
        gameSession.setNextParticipant();
        refreshBoard();
    }

    private void setCurrentPawnAndRefreshBoard(Cell clickedCell) {
        gameSession.setCurrentPiece(clickedCell.getIsOccupiedBy());
        gameSession.getCurrentParticipant().movePawn((Pawn) gameSession.getCurrentPiece(), board, dice);
        refreshBoard();
    }


    private void refreshBoard() {
        boardView.getChildren().removeIf(node -> node instanceof Circle);
        boardView.initialiseBoard();
        boardView.getChildren().removeIf(node -> node instanceof VBox);
        calculatingPawns();
        boardView.initialisePawns(boardView.getTotalPawnsArray());
        boardView.intialiseButtonBox();
    }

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
