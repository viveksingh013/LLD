package com.example.tictactoe;

public class OWonStates implements IGameState {
    @Override
    public boolean isGameOver() {
        return true;
    }
}