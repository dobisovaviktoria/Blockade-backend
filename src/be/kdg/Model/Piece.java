package be.kdg.Model;

public abstract class Piece {
    private int x;
    private int y;
    private Colors color;

    public Piece(int x, int y, Colors color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Colors getColor() {
        return color;
    }

    public void setColor(Colors color) {
        this.color = color;
    }

    public Coordinate getPosition() {
        return new Coordinate(this.getX(), this.getY());
    }

    public void setPosition(int x, int y) {
    }
}
