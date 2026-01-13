package org.wata.example.domain;

public enum Move {
    ROCK,
    PAPER,
    SCISSORS;

    public Result compareWith(Move other) {
        if (this == other) {
            return Result.DRAW;
        }

        return switch (this) {
            case ROCK -> other == SCISSORS ? Result.WIN : Result.LOSS;
            case PAPER -> other == ROCK ? Result.WIN : Result.LOSS;
            case SCISSORS -> other == PAPER ? Result.WIN : Result.LOSS;
        };
    }

    @Override
    public String toString() {
        return switch (this) {
            case ROCK -> "Rock";
            case PAPER -> "Paper";
            case SCISSORS -> "Scissors";
        };
    }
}
