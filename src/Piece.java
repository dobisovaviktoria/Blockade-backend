public class Piece {
    private int x;
    private int y;
    private boolean selected;

    public Piece(int initialX, int initialY) {
        this.x = initialX;
        this.y = initialY;
    }

    public int getX() {return x;}

    public int getY() {return y;}

    public void move(int newX, int newY) {x = newX;y = newY;}

    public void setPosition(boolean selected) {this.selected = selected;}


}

