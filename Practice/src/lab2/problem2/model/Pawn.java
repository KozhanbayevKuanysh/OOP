package lab2.problem2.model;

import lab2.problem2.board.Board;

public class Pawn extends Piece {
	
	public Pawn(Position a, char color) {
        super(a, color);
    }
	
	@Override
	public boolean isLegalMove(Position b, Board board) {
		return b.getRow() == a.getRow() + 1 && b.getCol() == a.getCol();
	}
}
