package org.wata.example.application;

import org.wata.example.domain.Move;
import org.wata.example.domain.Player;
import org.wata.example.domain.Result;
import org.wata.example.domain.RoundResult;

import java.util.ArrayList;
import java.util.List;

public class GameManager {
    private final Player playerA;
    private final Player playerB;
    private final List<RoundResult> results;
    private final GameRenderer renderer;
    private final int totalRounds;

    public GameManager(Player playerA, Player playerB, int totalRounds) {
        this.playerA = playerA;
        this.playerB = playerB;
        this.totalRounds = totalRounds;
        this.results = new ArrayList<>();
        this.renderer = new GameRenderer();
    }

    public void playGame() {
        renderer.displayWelcome();

        for (int round = 1; round <= totalRounds; round++) {
            playRound(round);
            renderer.displayProgress(round, totalRounds);
        }

        renderer.displayFinalResults(playerA, playerB, results);
    }

    private void playRound(int roundNumber) {
        renderer.displayRoundStart(roundNumber);

        Result result;
        Move moveA;
        Move moveB;

        // Keep playing until someone wins

        // Make moves
        moveA = playerA.makeMove();
        moveB = playerB.makeMove();

        // Display both moves on the board
        renderer.displayBothMoves(playerA.getName(), moveA, playerB.getName(), moveB);

        // Compare moves
        result = moveA.compareWith(moveB);

        // Display play result
        renderer.displayPlayResult(result, playerA.getName(), playerB.getName());

        // Continue if it's a draw
        if (result == Result.DRAW) {
            System.out.println("Playing again...");
        }


        // Update stats for the round winner
        updatePlayerStats(result);

        // Display round summary
        renderer.displayRoundSummary(roundNumber, playerA.getName(), playerA.getWins(),
                                    playerB.getName(), playerB.getWins());

        // Record the final winning/losing moves of the round
        results.add(new RoundResult(roundNumber, moveA, moveB, result));
    }

    private void updatePlayerStats(Result result) {
        switch (result) {
            case WIN -> {
                playerA.recordWin();
                playerB.recordLoss();
            }
            case LOSS -> {
                playerA.recordLoss();
                playerB.recordWin();
            }
            case DRAW -> {
                playerA.recordDraw();
                playerB.recordDraw();
            }
        }
    }

    public Player getPlayerA() {
        return playerA;
    }

    public Player getPlayerB() {
        return playerB;
    }

    public List<RoundResult> getResults() {
        return new ArrayList<>(results);
    }
}

