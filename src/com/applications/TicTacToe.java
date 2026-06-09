package com.applications;

import java.util.Scanner;

public class TicTacToe {

	// Initialize board
	static void initializeBoard(char[][] board) {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				board[i][j] = ' ';
			}
		}
	}

	// Display board
	static void boardPrint(char[][] board) {
		System.out.println("-------------");

		for (int i = 0; i < 3; i++) {
			System.out.print("| ");

			for (int j = 0; j < 3; j++) {
				System.out.print(board[i][j] + " | ");
			}

			System.out.println();
			System.out.println("-------------");
		}
	}

	// Change player
	static char changePlayer(char player) {
		return (player == 'X') ? 'O' : 'X';
	}

	// Check rows
	static boolean checkRows(char[][] board, char player) {
		for (int i = 0; i < 3; i++) {
			if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
				return true;
			}
		}
		return false;
	}

	// Check columns
	static boolean checkColumns(char[][] board, char player) {
		for (int j = 0; j < 3; j++) {
			if (board[0][j] == player && board[1][j] == player && board[2][j] == player) {
				return true;
			}
		}
		return false;
	}

	// Check diagonals
	static boolean checkDiagonals(char[][] board, char player) {

		if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
			return true;
		}

		if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
			return true;
		}

		return false;
	}

	// Final winner check
	static boolean isWinner(char[][] board, char player) {
		if (checkRows(board, player) || checkColumns(board, player) || checkDiagonals(board, player)) {
			return true;
		}

		return false;
	}

	// Check board full
	static boolean isBoardFull(char[][] board) {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (board[i][j] == ' ') {
					return false;
				}
			}
		}
		return true;
	}

	// Check game over
	static boolean isGameOver(char[][] board, char player) {
		if (isWinner(board, player)) {
			boardPrint(board);
			System.out.println("Player " + player + " Wins!");
			return true;
		}

		if (isBoardFull(board)) {
			boardPrint(board);
			System.out.println("Game Draw!");
			return true;
		}

		return false;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		char[][] board = new char[3][3];

		initializeBoard(board);

		char currentPlayer = 'X';
		boolean gameOver = false;

		while (!gameOver) {

			boardPrint(board);
			int row;
			int col;
			// Input handling
			try {
				System.out.println("Player " + currentPlayer);
				System.out.print("Enter row (0-2): ");
				row = sc.nextInt();
				col = sc.nextInt();
			} catch (Exception e) {
				System.out.println("Invalid input! Please enter numbers only.");
				sc.nextLine(); // clear buffer
				continue;
			}

			if (row < 0 || row > 2 || col < 0 || col > 2) {
				System.out.println("Invalid Position!");
				continue;
			}

			if (board[row][col] != ' ') {
				System.out.println("Cell already occupied!");
				continue;
			}

			board[row][col] = currentPlayer;

			gameOver = isGameOver(board, currentPlayer);

			if (!gameOver) {
				currentPlayer = changePlayer(currentPlayer);
			}
		}

		sc.close();
	}
}