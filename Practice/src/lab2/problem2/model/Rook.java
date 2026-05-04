package lab2.problem2.model;

import lab2.problem2.board.Board;

public class Rook extends Piece {
	
	public Rook(Position a, char color) {
        super(a, color);
    }
	
	@Override
	public boolean isLegalMove(Position b, Board board) {
		return (a.getRow() == b.getRow() || a.getCol() == b.getCol()) && !a.equals(b);
	}
	
	
}
