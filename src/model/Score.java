package model;

public class Score {

    private int value;

    public Score(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Score{" + "value=" + value + '}';
    }
}
