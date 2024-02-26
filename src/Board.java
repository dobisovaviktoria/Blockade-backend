import java.util.ArrayList;

public class Board {


    private ArrayList<Barrier> barriers;

    public Board() {
        barriers = new ArrayList<>();
    }

    public void placeBarrier(Barrier barrier) {
        barriers.add(barrier);
        // Add barrier/white pieces to the collection
    }

    // Other methods for managing barriers

    public void placeOnBoard(){

    }



    int [][] cells = {};
    private int activePawn;
    private int gridSize;
    private int duration;
}
