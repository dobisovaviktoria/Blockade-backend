package be.kdg.Model;

public class Move {
    private Participant player;
    private Pawn pawn;
    private Coordinate start;
    private Coordinate end;

    public Move(Participant player, Pawn pawn, Coordinate start, Coordinate end) {
        this.player = player;
        this.pawn = pawn;
        this.start = start;
        this.end = end;
    }

    // Getters and Setters
    public Participant getPlayer() {
        return player;
    }

    public Pawn getPawn() {
        return pawn;
    }

    public Coordinate getStart() {
        return start;
    }

    public Coordinate getEnd() {
        return end;
    }
}
