package application;

import chess.ChessMatch;

public class Project {

	public static void main(String[] args) {
		
		ChessMatch match = new ChessMatch();
		
		UI.printBoard(match.getPieces());
	}

}
