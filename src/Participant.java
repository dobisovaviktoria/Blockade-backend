import java.util.LinkedList;

public abstract class Participant {
    private int id;
    private String name;
    private Color color; // Make sure you have an enum Color defined
    private final LinkedList<Pawn> pawns = new LinkedList<>();

    // Constructor
    public Participant(String name, Color color) {
        this.name = name;
        this.color = color;
        initializePawns();
    }

    private void initializePawns() {
        for (int i = 0; i < 5; i++) {
            // TODO: implement the correct instantiation of pawns
            pawns.add(new Pawn(getColor(), getColor().getX(), getColor().getY()));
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

    public LinkedList<Pawn> getPawns() {
        return pawns;
    }

    @Override
    public String toString() {
        return "Participant{" +
                "name='" + name + '\'' +
                ", color=" + color +
                ", pawns=" + pawns +
                '}';
    }
}