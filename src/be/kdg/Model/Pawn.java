package be.kdg.Model;

public class Pawn extends Piece {
    private int x;
    private int y;
    private int startX;
    private int startY;
    private Colors colors;
    private boolean selected;

    public Pawn(Colors colors, int positionX, int positionY) {
        super(positionX, positionY, colors);
        this.startX = positionX;
        this.x = positionX;
        this.y = positionY;
        this.startY = positionY;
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

    public int getStartX() {
        return startX;
    }

    public void setStartX(int startX) {
        this.startX = startX;
    }

    public int getStartY() {
        return startY;
    }

    public void setStartY(int startY) {
        this.startY = startY;
    }

    @Override
    public String toString() {
        return "{ x=" + x +
                ", y=" + y +
                ", colors=" + getColor() + " }"
                ;
    }

    @Override
    public Coordinate getPosition() {
        return new Coordinate(this.getX(), this.getY());
    }

    @Override
    public void setPosition(int column, int row) {
        this.x = column;
        this.y = row;
    }

    protected void move(int newX, int newY) {
    }
}
