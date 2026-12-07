package com.POC;

import java.util.Scanner;

public class TicTokToe {

	static Scanner sc = new Scanner(System.in);
	static char[][] board = new char[3][3];
	static char player = 'X';

	public static void main(String[] args) {

//		board instailization values
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board.length; j++) {
				board[i][j] = ' ';
			}
		}

//		Game start
		System.out.println("Start Game !!!!");

//		board print the multiple time for using while loop
		while (true) {
			printBoard();
			System.out.println(player + "'s  Turn !!!!!");
			System.out.println("Please choose row (0-2)");
			int row = sc.nextInt();
			System.out.println("Please choose column (0-2)");
			int col = sc.nextInt();
			System.out.println("(" + row + "," + col + ")");
			if (row < 0 || row > 2 || col < 0 || col > 2 || board[row][col] != ' ') {
				System.out.println("Invalid Move so, Please choose again");
				continue;
			}
			board[row][col] = player;

//		calling winner checking method
			if (checkWinner()) {
				System.out.println("####################################");
				System.out.println();
				System.out.println(player + " is Winner !!!!");
				printBoard();
				break;
			}

//			vcalling the check is Board Full or not
			if (isBoardFull()) {
				System.out.println("Board is full So,match is drow WOOOW!!");
				printBoard();
				break;
			}

//			change the player truns
			player = (player == 'X') ? 'Y' : 'X';
		}
	}

//	is Board Full check method full or not
	static boolean isBoardFull() {
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board.length; j++) {
				if (board[i][j] == ' ') {
					return false;
				}
			}
		}

		return true;
	}

//	Winner checking method 
	static boolean checkWinner() {
//		rows checking
		for (int i = 0; i < board.length; i++) {
			if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
				return true;
			}
		}

//		columns checking
		for (int i = 0; i < board.length; i++) {
			if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
				return true;
			}
		}

//		diagonal checking
		if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
			return true;
		}
		if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
			return true;
		}

		return false;
	}

//	Tic Tok Toe board print
	static void printBoard() {
		System.out.println("-------------------");

		for (int i = 0; i < board.length; i++) {
			System.out.print("|");
			for (int j = 0; j < board.length; j++) {
				System.out.print("  " + board[i][j] + "  |");
			}
			System.out.println();
			System.out.println("-------------------");
		}
	}
}
