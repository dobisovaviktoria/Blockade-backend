public enum Color {
    RED(2, 15), GREEN(6, 15), YELLOW(10, 15), BLUE(14, 15), WHITE(0, 0);

    private final int x;
    private final int y;

    Color(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public String toString() {
        return "Color{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
