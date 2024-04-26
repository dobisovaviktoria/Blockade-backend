package be.kdg.Model;

public class Cell {
    private boolean isOccupied = false;

    private Pawn isOccupiedBy = null;
    private boolean isCell = false;

    public boolean isBlocked() {
        return isBlocked;
    }

    public void setBlocked(boolean blocked) {
        isBlocked = blocked;
    }

    private boolean isBlocked = false;
    private boolean possiblePosition = false;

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


    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public Pawn getIsOccupiedBy() {
        return isOccupiedBy;
    }

    public void setIsOccupiedBy(Pawn isOccupiedBy) {
        this.isOccupiedBy = isOccupiedBy;
    }

    @Override
    public String toString() {
        if (isBlocked()){
            return "B";
        }
        if (isOccupied) {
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
