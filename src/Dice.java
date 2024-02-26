import java.util.Random;

public class Dice {
    private static final Random random = new Random();
    private int value;

    public Dice(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public void rollDice()   {
        this.setValue(random.nextInt(6) + 1);
    }

    @Override
    public String toString() {
        return "Dice{" +
                "value=" + value +
                '}';
    }
}
