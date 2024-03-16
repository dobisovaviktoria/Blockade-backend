package be.kdg.Model;

public class Cell {
    private Piece isOccupiedBy = null;
    private boolean isCell = false;
    private boolean possiblePosition = false;

    public Piece isOccupiedBy() {
        return isOccupiedBy;
    }

    public void setOccupiedBy(Piece occupiedBy) {
        isOccupiedBy = occupiedBy;
    }

    public boolean isCell() {
        return isCell;
    }

    public void setCell(boolean cell) {
        isCell = cell;
    }

    //methods

    public boolean isPossiblePosition() {
        return possiblePosition;
    }

    public void setPossiblePosition(boolean possiblePosition) {
        this.possiblePosition = possiblePosition;
    }

    @Override
    public String toString() {
        if (isOccupiedBy instanceof Pawn) {
            return "X";
        }
        if (possiblePosition) {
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
