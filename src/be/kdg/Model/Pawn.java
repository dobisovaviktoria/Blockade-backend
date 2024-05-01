package be.kdg.Model;

public class Pawn extends Piece{
    private int x;
    private int y;
    private Colors colors;
    private boolean selected;

    public Pawn(Colors colors, int positionX, int positionY) {
        super(positionX, positionY ,colors);
        this.x = positionX;
        this.y = positionY;
        this.colors = colors;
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

    @Override
    public Colors getColor() {
        return colors;
    }

    public void setColor(Colors colors) {
        this.colors = colors;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    @Override
    public String toString() {
        return  "{ x=" + x +
                ", y=" + y +
                ", colors=" + colors + " }"
                ;
    }

    @Override
    public void setPosition(int column, int row) {
        this.x = column;
        this.y = row;
    }

    protected void move(int newX, int newY) {
    }
}
