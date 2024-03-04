package Model;

import Model.Pawn;

import java.util.ArrayList;

public abstract class Participant {
    private int id;
    private String name;
    private Color color;
    private final ArrayList<Pawn> pawns = new ArrayList<>();

    // Constructor
    public Participant(String name, Color color) {
        this.name = name;
        this.color = color;
        initializePawns();
    }

    private void initializePawns() {
        for (int i = 0; i < 5; i++) {
            pawns.add(new Pawn(getColor(), getColor().getStartX(), getColor().getStartY()));
        }
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public ArrayList<Pawn> getPawns() {
        return pawns;
    }

    @Override
    public String toString() {
        return "Model.Participant{" +
                "name='" + name + '\'' +
                ", color=" + color +
                ", pawns=" + pawns +
                '}';
    }
}