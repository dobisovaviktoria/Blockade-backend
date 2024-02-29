public enum Color {
    RED(2, 14), GREEN(5, 14), YELLOW(8, 14), BLUE(11, 14), WHITE(0, 0);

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
