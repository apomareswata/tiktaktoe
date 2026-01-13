package org.wata.example.domain;

public abstract class Player {
    private final String name;
    private int wins;
    private int losses;
    private int draws;

    public Player(String name) {
        this.name = name;
        this.wins = 0;
        this.losses = 0;
        this.draws = 0;
    }

    public abstract Move makeMove();

    public void recordWin() {
        wins++;
    }

    public void recordLoss() {
        losses++;
    }

    public void recordDraw() {
        draws++;
    }

    public String getName() {
        return name;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public int getDraws() {
        return draws;
    }

    public int getTotalGames() {
        return wins + losses + draws;
    }
}
