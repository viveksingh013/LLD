package com.example.tictactoe.GameStates;

import com.example.tictactoe.IGameState.IGameState;

public class inProgressState implements IGameState {
    @Override
    public boolean isGameOver() {
        return false;
    }

    @Override
    public String getResult() {
        return "Game is still in progress";
    }
}
