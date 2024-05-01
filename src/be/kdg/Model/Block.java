package be.kdg.Model;

public class Block extends Piece {
    private Colors color = Colors.WHITE;

    public Block(int x, int y) {
        super(x, y, Colors.WHITE);
    }

    @Override
    public Colors getColor() {
        return color;
    }

    @Override
    public String toString() {
        // Use getX() and getY() from the Piece class
        return "Block{" +
                "x=" + getX() +
                ", y=" + getY() +
                ", color=" + color +
                '}';
    }
}
