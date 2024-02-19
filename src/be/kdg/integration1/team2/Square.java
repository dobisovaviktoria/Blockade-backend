package be.kdg.integration1.team2;

public class Square {
    public enum Enum{
        SYMBOLX,SYMBOLY,EPMTY;
    }
    private int Width = 5;
    private int Height = 5;
    Board board;
    public Square(int width, int height) {
        this.Width = width;
        this.Height = height;
        this.board = new Board();
    }
}
