package com.example.tictactoe;

import com.example.tictactoe.Board.Board;
import com.example.tictactoe.Board.Position;
import com.example.tictactoe.GameContext.GameContext;
import com.example.tictactoe.IBoardGame.IBoardGame;
import com.example.tictactoe.IPlayerStrategy.IPlayerStrategy;

public class TicTacToeGame implements IBoardGame {
    private final Board board;
    private final Player playerX;
    private final Player playerO;
    private Player currentPlayer;
    private final GameContext gameContext;

    public TicTacToeGame(IPlayerStrategy xStrategy, IPlayerStrategy oStrategy,
                         int rows, int columns) {
        this.board = new Board(rows, columns);
        this.playerX = new Player(Symbol.X, xStrategy);
        this.playerO = new Player(Symbol.O, oStrategy);
        this.currentPlayer = playerX;
        this.gameContext = new GameContext();
    }

    @Override
    public void play() {
        while (!gameContext.isGameOver()) {
            board.print();
            Position position = currentPlayer.makeMove(board);
            board.makeMove(position, currentPlayer.getSymbol());
            board.checkGameState(gameContext);
            if (!gameContext.isGameOver()) {
                switchPlayer();
            }
        }
        board.print();
        announceResult();
    }

    @Override
    public void switchPlayer() {
        currentPlayer = currentPlayer == playerX ? playerO : playerX;
    }

    @Override
    public void announceResult() {
        System.out.println(gameContext.getResult());
    }
}
