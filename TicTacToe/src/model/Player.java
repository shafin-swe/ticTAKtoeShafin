package model;

public class Player extends Person {
    private char symbol;
    private int score;

    public Player(String name, char symbol) {
        super(name);
        this.symbol = symbol;
        this.score = 0;
    }

    public char getSymbol() {
        return symbol;
    }

    public int getScore() {
        return score;
    }

    public void increaseScore() {
        score++;
    }

    public void resetScore() {
        score = 0;
    }

    @Override
    public String displayDetails() {
        return getName() + " (" + symbol + "): " + score;
    }
}
