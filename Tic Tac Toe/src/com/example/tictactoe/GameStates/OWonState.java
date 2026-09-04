package com.example.tictactoe.GameStates;

import com.example.tictactoe.IGameState.IGameState;

public class OWonState implements IGameState {
    @Override
    public boolean isGameOver() {
        return true;
    }

    @Override
    public String getResult() {
        return "O won";
    }
}