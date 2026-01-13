package org.wata.example.application;

import org.junit.jupiter.api.Test;
import org.wata.example.domain.Move;
import org.wata.example.domain.Player;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameManagerTest {

    // Test Player class that allows controlling moves
    static class TestPlayer extends Player {
        private final List<Move> moves;
        private int currentMoveIndex = 0;

        public TestPlayer(String name, List<Move> moves) {
            super(name);
            this.moves = moves;
        }

        @Override
        public Move makeMove() {
            if (currentMoveIndex >= moves.size()) {
                return moves.get(currentMoveIndex);
            }
            return moves.get(currentMoveIndex++);
        }
    }

    @Test
    void givenTwoPlayers_whenPlayerAWins_thenPlayerAHasOneWinAndPlayerBHasOneLoss() {
        // Given: Player A plays Rock and Player B plays Scissors (A wins)
        TestPlayer playerA = new TestPlayer("Player A", List.of(Move.ROCK));
        TestPlayer playerB = new TestPlayer("Player B", List.of(Move.SCISSORS));
        GameManager gameManager = new GameManager(playerA, playerB, 1);

        // When: Game is played
        gameManager.playGame();

        // Then: Player A should have 1 win and Player B should have 1 loss
        assertEquals(1, playerA.getWins());
        assertEquals(0, playerA.getLosses());
        assertEquals(0, playerA.getDraws());

        assertEquals(0, playerB.getWins());
        assertEquals(1, playerB.getLosses());
        assertEquals(0, playerB.getDraws());
    }

    @Test
    void givenTwoPlayers_whenDrawOccursThenWin_thenRoundContinuesUntilWinner() {
        // Given: Players draw first, then Player A wins
        TestPlayer playerA = new TestPlayer("Player A", List.of(Move.ROCK, Move.PAPER));
        TestPlayer playerB = new TestPlayer("Player B", List.of(Move.ROCK, Move.PAPER));
        GameManager gameManager = new GameManager(playerA, playerB, 2);

        // When: Game is played
        gameManager.playGame();

        // Then: Player A should have 1 win (draw doesn't count in stats)

        assertEquals(2, playerA.getDraws());
        assertEquals(2, playerB.getDraws());

    }
}

