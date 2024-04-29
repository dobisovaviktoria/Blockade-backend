package be.kdg.Model;

public class Block extends Piece{
    private int x;
    private int y;
    private Colors color = Colors.WHITE;

    public Block(int x, int y) {
        super(x, y, Colors.WHITE);
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public void setX(int x) {
        this.x = x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public void setY(int y) {
        this.y = y;
    }

    @Override
    public Colors getColor() {
        return color;
    }
}
