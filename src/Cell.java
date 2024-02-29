public class Cell {
    private Piece piece;
    private boolean isCell = false;
    private boolean position = false;
    private boolean start = false;

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    public boolean isCell() {
        return isCell;
    }

    public void setCell(boolean cell) {
        isCell = cell;
    }

    public boolean isPosition() {
        return position;
    }

    public boolean isStart() {
        return start;
    }

    public void setStart(boolean start) {
        this.start = start;
    }

    //methods
    public boolean isOccupied(){
        return getPiece() == null;
    }

    public void setPosition(boolean position) {
        this.position = position;
    }

    @Override
    public String toString() {
        if (start) {
            return "X";
        }
        if (position) {
            return "[]";
        } else {
            if (isCell) {
                return "0";
            } else {
                return " ";
            }
        }
    }
}
