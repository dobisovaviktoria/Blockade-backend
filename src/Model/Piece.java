package Model;

public abstract class Piece {
    private int x;
    private int y;
    private Color color;
    private boolean selected;

    public Piece(Color color, int positionX, int positionY) {
        this.color = color;
        this.x = positionX;
        this.y = positionY;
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

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    @Override
    public String toString() {
        return "Model.Piece{" +
                "x=" + x +
                ", y=" + y +
                ", color=" + color +
                ", selected=" + selected +
                '}';
    }

    protected void setPosition(int column, int row) {
        this.x = column;
        this.y = row;
    }

    protected void move(int newX, int newY) {
    }
}
