import java.util.ArrayList;

public class Board {
    int [][] cells = {};
    private int activePawn;
    private int gridSize;
    private int duration;
    private ArrayList<Blockade> blockades;

    public Board() {
        blockades = new ArrayList<>();
    }

    public void placeBarrier(Blockade blockade) {
        blockades.add(blockade);
        // Add barrier/white pieces to the collection
    }

    // Other methods for managing barriers

    public void placeOnBoard(){

    }
}
