package org.wata.example;

import org.wata.example.application.GameManager;
import org.wata.example.config.GameConfig;
import org.wata.example.domain.AlwaysPaperPlayer;
import org.wata.example.domain.Player;
import org.wata.example.domain.RandomPlayer;

public class Main {
    public static void main(String[] args) {
        // Create players
        Player playerA = new RandomPlayer("Random Player");
        Player playerB = new AlwaysPaperPlayer("Paper Player");

        // Create game manager with total rounds
        GameManager gameManager = new GameManager(playerA, playerB, GameConfig.TOTAL_ROUNDS);

        // Play the game
        gameManager.playGame();
    }
}