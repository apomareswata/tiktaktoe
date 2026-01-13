package org.wata.example.domain;

public record RoundResult(int roundNumber, Move moveA, Move moveB, Result result) {
    @Override
    public String toString() {
        return String.format("Round %d: %s vs %s -> %s",
            roundNumber, moveA, moveB, result);
    }
}
