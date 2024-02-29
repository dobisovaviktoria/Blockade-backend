public class Cell {
    /*public int [][] position = {};
    private boolean blockade;
    private Pawn pawn;*/


    private Piece piece;
    private boolean isCell = false;
    private boolean position = false;
    private boolean start = false;
    public boolean isCell() {
        return isCell;
    }

    public void setStart(boolean start) {
        this.start = start;
    }

    public void setCell(boolean cell) {
        isCell = cell;
    }

    //methods
    public void isOccupied(){

    }

    public void setPosition(boolean position) {
        this.position = position;
    }

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    @Override
    public String toString(){
        if (start){
            return "X";
        }
        if (position){
            return "[]";
        }else {
            if (isCell){
                return "0";
            }else {
                return " ";
            }
        }
    }
}
