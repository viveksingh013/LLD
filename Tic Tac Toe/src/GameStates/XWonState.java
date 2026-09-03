package com.example.tictactoe;

public class XWonState implements IGameState {
    @Override
    public boolean isGameOver() {
        return true;
    }
}