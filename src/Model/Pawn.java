package Model;

import Model.Piece;

public class Pawn extends Piece {
    private Color color;
    private int x;
    private int y;

    public Pawn(Color color, int positionX, int positionY) {
        super(color, positionX, positionY);
    }
}
