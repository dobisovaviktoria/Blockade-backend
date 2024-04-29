package be.kdg.Model;

public class Cell {

    private Piece isOccupiedBy = null;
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


    public Piece getIsOccupiedBy() {
        return isOccupiedBy;
    }

    public void setIsOccupiedBy(Piece isOccupiedBy) {
        this.isOccupiedBy = isOccupiedBy;
    }
    @Override
    public String toString(){
        if (isPossiblePosition()){
            return "{}";
        }
        else if (isCell){
            return "C";
        } else {
            return " ";
        }
    }

}
