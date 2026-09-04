package com.example.tictactoe;

import com.example.tictactoe.Board.Board;
import com.example.tictactoe.Board.Position;
import com.example.tictactoe.IPlayerStrategy.IPlayerStrategy;

public class Player {
    private final Symbol symbol;
    private final IPlayerStrategy strategy;

    public Player(Symbol symbol, IPlayerStrategy strategy) {
        if (symbol == null || symbol == Symbol.EMPTY || strategy == null) {
            throw new IllegalArgumentException("A player needs a symbol and strategy");
        }
        this.symbol = symbol;
        this.strategy = strategy;
    }

    public Position makeMove(Board board) {
        return strategy.makeMove(board);
    }

    public Symbol getSymbol() {
        return symbol;
    }
}
