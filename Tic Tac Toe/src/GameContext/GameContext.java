package com.example.tictactoe;

public class GameContext {
    private IGameState gameState;

    void setState(IGameState gameState) {
        this.gameState = gameState;
    }

    boolean isGameOver() {
        return gameState.isGameOver();
    }
}