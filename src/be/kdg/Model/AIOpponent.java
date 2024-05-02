package be.kdg.Model;

import java.util.*;

public class AIOpponent extends Participant {

    public AIOpponent(Colors colors) {
        super("CPU", colors);
    }

    public  Map<Pawn, List<Coordinate>> getAllValidMoves(Board board, Dice dice) {
        Map<Pawn, List<Coordinate>> allPossibleValidMoves = new HashMap<>();
        List<Coordinate> coordinates = new ArrayList<>();
        for (Pawn pawn : this.getPawns()) {
            this.setValidCellToMoveTo(dice.getValue(), pawn.getY(), pawn.getX(), null, board, coordinates);
            allPossibleValidMoves.put(pawn, coordinates);
        }
        return allPossibleValidMoves;
    }
}
