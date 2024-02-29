import java.util.LinkedList;

public class Pawn extends Piece {
    private Color color;
    private int x;
    private int y;

    public Pawn(Color color, int positionX, int positionY) {
        this.color = color;
        this.x = positionX;
        this.y = positionY;
    }

    public void move(int newX, int newY) {
        // Implement logic to move the pawn to newX, newY position
        // Check if the move is valid according to the game rules
        // Update the position of the pawn
        this.x = newX;
        this.y = newY;
    }

    public LinkedList<Piece> getBlockades() {
        // Implement logic to check for blockades around the pawn's position
        // Return a list of pieces that form blockades with the pawn
        return new LinkedList<>(); // Placeholder, implement actual logic
    }
}
