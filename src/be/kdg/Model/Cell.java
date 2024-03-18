package be.kdg.Model;

public class Cell {
    private boolean isOccupied = false;


    private boolean isCell = false;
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

    @Override
    public String toString() {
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
