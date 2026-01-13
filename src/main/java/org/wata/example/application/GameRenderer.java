package org.wata.example.application;

import org.wata.example.domain.Move;
import org.wata.example.domain.Player;
import org.wata.example.domain.Result;
import org.wata.example.domain.RoundResult;

import java.util.List;

public class GameRenderer {

    public void displayWelcome() {
        System.out.println("=".repeat(50));
        System.out.println("    WELCOME TO ROCK, PAPER, SCISSORS");
        System.out.println("=".repeat(50));
        System.out.println();
    }

    public void displayRoundStart(int roundNumber) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("ROUND " + roundNumber);
        System.out.println("=".repeat(50));
    }

    public void displayBothMoves(String playerAName, Move moveA, String playerBName, Move moveB) {
        System.out.println("\n" + "-".repeat(50));
        System.out.printf(playerAName + " vs " + playerBName);
        System.out.println("-".repeat(50));
        displayComparisonBoard(playerAName, moveA, playerBName, moveB);
    }

    public void displayPlayResult(Result result, String playerAName, String playerBName) {
        System.out.println();
        switch (result) {
            case WIN -> System.out.println(">>> " + playerAName + " WINS THIS PLAY! <<<");
            case LOSS -> System.out.println(">>> " + playerBName + " WINS THIS PLAY! <<<");
            case DRAW -> System.out.println(">>> IT'S A DRAW! <<<");
        }
    }

    private void displayComparisonBoard(String playerAName, Move moveA, String playerBName, Move moveB) {
        String[] artA = getMoveArt(moveA).split("\n");
        String[] artB = getMoveArt(moveB).split("\n");

        System.out.println();
        for (int i = 0; i < artA.length; i++) {
            System.out.printf("%-25s     %-25s\n", artA[i], artB[i]);
        }
    }

    private String getMoveArt(Move move) {
        return switch (move) {
            case ROCK -> """
                    _______
                ---'   ____)
                      (_____)
                      (_____)
                      (____)
                ---.__(___)
                """;
            case PAPER -> """
                    _______
                ---'   ____)____
                          ______)
                          _______)
                         _______)
                ---.__________)
                """;
            case SCISSORS -> """
                    _______
                ---'   ____)____
                          ______)
                       __________)
                      (____)
                ---.__(___)
                """;
        };
    }

    public void displayRoundResult(RoundResult result) {
        System.out.println(result);
    }

    public void displayFinalResults(Player playerA, Player playerB, List<RoundResult> results) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("    FINAL RESULTS");
        System.out.println("=".repeat(50));

        System.out.printf("\n%s:\n", playerA.getName());
        System.out.printf("  Wins: %d\n", playerA.getWins());
        System.out.printf("  Losses: %d\n", playerA.getLosses());
        System.out.printf("  Draws: %d\n", playerA.getDraws());

        System.out.printf("\n%s:\n", playerB.getName());
        System.out.printf("  Wins: %d\n", playerB.getWins());
        System.out.printf("  Losses: %d\n", playerB.getLosses());
        System.out.printf("  Draws: %d\n", playerB.getDraws());

        System.out.println("\n" + "=".repeat(50));

        String winner = determineWinner(playerA, playerB);
        System.out.println(winner);
        System.out.println("=".repeat(50));
    }

    private String determineWinner(Player playerA, Player playerB) {
        if (playerA.getWins() > playerB.getWins()) {
            return String.format("%s WINS THE GAME!", playerA.getName().toUpperCase());
        } else if (playerB.getWins() > playerA.getWins()) {
            return String.format("%s WINS THE GAME!", playerB.getName().toUpperCase());
        } else {
            return "IT'S A TIE!";
        }
    }

    public void displayRoundSummary(int roundNumber, String playerAName, int playerAScore, String playerBName, int playerBScore) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("ROUND " + roundNumber + " COMPLETE!");
        System.out.println("-".repeat(50));
        System.out.printf("%-25s Score: %d\n", playerAName, playerAScore);
        System.out.printf("%-25s Score: %d\n", playerBName, playerBScore);
        System.out.println("=".repeat(50));
    }

    public void displayProgress(int currentRound, int totalRounds) {
        if (currentRound % 10 == 0) {
            System.out.printf("\n>>> Progress: %d/%d rounds completed <<<\n", currentRound, totalRounds);
        }
    }
}
