package lab2.problem2.model;

import lab2.problem2.board.Board;

public abstract class Piece {
	public Position a;
	public char color;
	
	public Piece (Position a, char color) {
		this.a = a;
		this.color = color;
	}
	public char getColor() {
		return color;
	}
	public abstract boolean isLegalMove(Position b, Board board);
}
