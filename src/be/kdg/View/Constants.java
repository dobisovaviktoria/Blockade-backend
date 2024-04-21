package be.kdg.View;

import be.kdg.Main;
import javafx.scene.paint.Color;

public class Constants {


    public static final Color CELL_COLOUR = Color.rgb(156, 115, 54);
    public static final Color POSSIBLE_POSITION_CELL_COLOUR = Color.rgb(126, 85, 24);
//    public static final int HEIGHT = 800;
//    public static final int WIDTH = 1000;
                          //Start screen
     public static final double V_BOX_SPACING_START_SCREEN = Main.screenWidth*0.009;
     public static  final double V_BOX_PADDING_START_SCREEN = Main.screenWidth*0.005;
                          //LoginScreen
    public static  final  double PLAYER_PROFILE_WIDTH = Main.screenWidth*0.1;
    public static  final  double PLAYER_PROFILE_HEIGHT = Main.screenHeight*0.18;
    public static final double V_BOX_SPACING_PROFILES = Main.screenWidth*0.015;
    public static final double V_GAP_LOGIN_SCREEN = Main.screenWidth*0.007;
    public static final double H_GAP_LOGIN_SCREEN = Main.screenHeight*0.15;
                         //Board
    public static final double CELL_SIZE= Main.screenHeight*0.025;
    public static final double COLUMN_SPAN_PAWN = Main.screenWidth*0.025;



    public static final String objective = "The goal is to reach the upper position of the board" +
            " with any of the pieces before the opponents.\n";
    public static final String gameInstructions = """
            First, players roll dice to decide who will be the first to play. In every turn,
            players advance with any of their pieces the amount of positions shown by the roll
            of the die, according to the following rules:
                        
            •	The piece may be advanced in any direction, but it is not possible to come back
                    in the same move.
            •	It is possible to pass over the other pieces.
            •	It is not possible to pass over the barricades.
            •	The piece cannot finish the move in the place occupied by another piece of the
                    same colour.
            •	The piece may finish the move in the place occupied by another piece of different
                    colour. In this case that piece is captured, and returns to the starting position.
            •	The piece may finish the move in the place occupied by a barricade. In this case
                    the barricade may be placed in any place of the board, except the bottom row and
                    the final position.
                    
                    """;
    public static final String gameEnd = "The winner is the first player or pair that reaches the upper" +
            " position of the board with any of the own pieces.\n";
}
