package org.wata.example.domain;

import java.util.Random;

public class RandomPlayer extends Player {
    private final Random random;

    public RandomPlayer(String name) {
        super(name);
        this.random = new Random();
    }

    @Override
    public Move makeMove() {
        Move[] moves = Move.values();
        return moves[random.nextInt(moves.length)];
    }
}
