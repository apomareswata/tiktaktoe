package org.wata.example.domain;

public class AlwaysPaperPlayer extends Player {
    public AlwaysPaperPlayer(String name) {
        super(name);
    }

    @Override
    public Move makeMove() {
        return Move.PAPER;
    }
}
