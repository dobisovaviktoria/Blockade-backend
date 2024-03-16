package be.kdg.Model;

public enum Color {
    RED(2, 14), GREEN(6, 14), YELLOW(10, 14), BLUE(14, 14), WHITE(0, 0);

    private final int startX;
    private final int startY;

    Color(int x, int y) {
        this.startX = x;
        this.startY = y;
    }

    public int getStartX() {
        return startX;
    }

    public int getStartY() {
        return startY;
    }

    @Override
    public String toString() {
        return name();
    }
}
