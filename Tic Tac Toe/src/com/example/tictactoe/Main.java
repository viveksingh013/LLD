package com.example.tictactoe;

import java.util.Scanner;

import com.example.tictactoe.IPlayerStrategy.IPlayerStrategy;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        IPlayerStrategy xStrategy = new HumanPlayerStrategy("Player X", scanner);
        IPlayerStrategy oStrategy = new HumanPlayerStrategy("Player O", scanner);
        new TicTacToeGame(xStrategy, oStrategy, 3, 3).play();
    }
}
