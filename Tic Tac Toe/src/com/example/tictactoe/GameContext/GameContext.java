package com.example.tictactoe.GameContext;

import com.example.tictactoe.IGameState.IGameState;
import com.example.tictactoe.GameStates.inProgressState;

public class GameContext {
    private IGameState gameState = new inProgressState();

    public void setState(IGameState gameState) {
        this.gameState = gameState;
    }

    public boolean isGameOver() {
        return gameState.isGameOver();
    }

    public String getResult() {
        return gameState.getResult();
    }
}