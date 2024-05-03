package be.kdg.Model;

import java.util.Random;

public class Dice {
    private static final Random random = new Random();
    private int value;

    public boolean isRolled() {
        return isRolled;
    }

    public void setRolled(boolean rolled) {
        isRolled = rolled;
    }

    private boolean isRolled;

    public Dice() {
        this.isRolled = false;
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
        return "be.kdg.Model.Dice{" +
                "value=" + value +
                '}';
    }
}
