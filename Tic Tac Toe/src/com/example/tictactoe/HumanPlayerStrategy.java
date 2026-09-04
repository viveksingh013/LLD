package com.example.tictactoe;

import java.util.Scanner;

import com.example.tictactoe.Board.Board;
import com.example.tictactoe.Board.Position;
import com.example.tictactoe.IPlayerStrategy.IPlayerStrategy;

public class HumanPlayerStrategy implements IPlayerStrategy {
    private final Scanner scanner;
    private final String playerName;

    public HumanPlayerStrategy(String playerName, Scanner scanner) {
        this.playerName = playerName;
        this.scanner = scanner;
    }

    @Override
    public Position makeMove(Board board) {
        while (true) {
            System.out.print(playerName + ", enter row and column: ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();
            Position position = new Position(row, col);
            if (board.isValidMove(position)) {
                return position;
            }
            System.out.println("That position is not available.");
        }
    }
}
