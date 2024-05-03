package be.kdg.Model;
import javafx.scene.paint.Color;

public enum Colors {
    RED(2, 14, Color.RED),
    GREEN(6, 14, Color.GREEN),
    YELLOW(10, 14, Color.YELLOW),
    BLUE(14, 14, Color.BLUE),
    WHITE(0, 0, Color.WHITE);

    private final int startX;
    private final int startY;
    private final Color color;

    Colors(int x, int y, Color color) {
        this.startX = x;
        this.startY = y;
        this.color = color;
    }

    public int getStartX() {
        return startX;
    }

    public int getStartY() {
        return startY;
    }

    public Color getPaint() {
        return color;
    }
    @Override
    public String toString(){
        return name();
    }
}
