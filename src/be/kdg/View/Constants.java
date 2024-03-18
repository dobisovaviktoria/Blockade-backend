package be.kdg.View;

import javafx.scene.paint.Color;

public class Constants {


    public static final Color CELL_COLOUR = Color.rgb(156, 115, 54);
    public static final Color POSSIBLE_POSITION_CELL_COLOUR = Color.rgb(126, 85, 24);
    public static final int HEIGHT = 800;
    public static final int WIDTH = 1000;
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
