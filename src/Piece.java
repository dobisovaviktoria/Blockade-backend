public class Piece {
    private int x;
    private int y;
    private Color color;
    private boolean selected;

    public Piece(int initialX, int initialY) {
        this.x = initialX;
        this.y = initialY;
    }

    public void move(int newX, int newY) {x = newX;y = newY;}

    public void setPosition(boolean selected) {this.selected = selected;}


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
        return "Piece{" +
                "x=" + x +
                ", y=" + y +
                ", color=" + color +
                ", selected=" + selected +
                '}';
    }
}

