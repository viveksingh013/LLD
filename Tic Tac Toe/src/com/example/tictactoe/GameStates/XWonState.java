package com.example.tictactoe.GameStates;

import com.example.tictactoe.IGameState.IGameState;

public class XWonState implements IGameState {
    @Override
    public boolean isGameOver() {
        return true;
    }

    @Override
    public String getResult() {
        return "X won";
    }
}