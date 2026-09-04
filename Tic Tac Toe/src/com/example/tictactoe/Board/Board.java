package com.example.tictactoe.Board;

import com.example.tictactoe.GameContext.GameContext;
import com.example.tictactoe.GameStates.DrawState;
import com.example.tictactoe.GameStates.OWonState;
import com.example.tictactoe.GameStates.XWonState;
import com.example.tictactoe.GameStates.inProgressState;
import com.example.tictactoe.Symbol;


public class Board {
	private final int rows;
	private final int columns;
	private final Symbol[][] grid;

	public Board(int rows, int columns) {
		if (rows <= 0 || columns <= 0) {
			throw new IllegalArgumentException("Board dimensions must be positive");
		}
		this.rows = rows;
		this.columns = columns;
		this.grid = new Symbol[rows][columns];
		for (int row = 0; row < rows; row++) {
			for (int col = 0; col < columns; col++) {
				grid[row][col] = Symbol.EMPTY;
			}
		}
	}

	public boolean isValidMove(Position position) {
		return position != null
				&& position.getRow() >= 0 && position.getRow() < rows
				&& position.getCol() >= 0 && position.getCol() < columns
				&& grid[position.getRow()][position.getCol()] == Symbol.EMPTY;
	}

	public void makeMove(Position position, Symbol symbol) {
		if (symbol == null || symbol == Symbol.EMPTY || !isValidMove(position)) {
			throw new IllegalArgumentException("Invalid move");
		}
		grid[position.getRow()][position.getCol()] = symbol;
	}

	public void checkGameState(GameContext context) {
		if (hasWinningLine(Symbol.X)) {
			context.setState(new XWonState());
		} else if (hasWinningLine(Symbol.O)) {
			context.setState(new OWonState());
		} else if (!hasEmptyCell()) {
			context.setState(new DrawState());
		} else {
			context.setState(new inProgressState());
		}
	}

	public void print() {
		for (int row = 0; row < rows; row++) {
			for (int col = 0; col < columns; col++) {
				System.out.print(grid[row][col]);
				if (col < columns - 1) {
					System.out.print(" | ");
				}
			}
			System.out.println();
		}
	}

	private boolean hasWinningLine(Symbol symbol) {
		for (int row = 0; row < rows; row++) {
			boolean winningRow = true;
			for (int col = 0; col < columns; col++) {
				winningRow &= grid[row][col] == symbol;
			}
			if (winningRow) {
				return true;
			}
		}
		for (int col = 0; col < columns; col++) {
			boolean winningColumn = true;
			for (int row = 0; row < rows; row++) {
				winningColumn &= grid[row][col] == symbol;
			}
			if (winningColumn) {
				return true;
			}
		}
		if (rows != columns) {
			return false;
		}
		boolean mainDiagonal = true;
		boolean oppositeDiagonal = true;
		for (int index = 0; index < rows; index++) {
			mainDiagonal &= grid[index][index] == symbol;
			oppositeDiagonal &= grid[index][rows - 1 - index] == symbol;
		}
		return mainDiagonal || oppositeDiagonal;
	}

	private boolean hasEmptyCell() {
		for (int row = 0; row < rows; row++) {
			for (int col = 0; col < columns; col++) {
				if (grid[row][col] == Symbol.EMPTY) {
					return true;
				}
			}
		}
		return false;
	}
}
