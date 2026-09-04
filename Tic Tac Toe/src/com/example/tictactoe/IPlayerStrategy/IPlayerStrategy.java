package com.example.tictactoe.IPlayerStrategy;

import com.example.tictactoe.Board.Board;
import com.example.tictactoe.Board.Position;

public interface IPlayerStrategy {
	Position makeMove(Board board);
}
