public class Cell {
    /*public int [][] position = {};
    private boolean blockade;
    private Pawn pawn;*/
    private boolean isCell = false;

    public boolean isCell() {
        return isCell;
    }

    public void setCell(boolean cell) {
        isCell = cell;
    }

    //methods
    public void isOccupied(){

    }

    @Override
    public String toString() {
        return isCell ? "0" : " ";
    }
}
