package Model;

public enum Color {
    RED(2, 15), GREEN(6, 15), YELLOW(10, 15), BLUE(14, 15), WHITE(0, 0);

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
        return "Model.Color{" +
                "x=" + startX +
                ", y=" + startY +
                '}';
    }
}
