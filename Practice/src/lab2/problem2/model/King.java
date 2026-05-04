package lab2.problem2.model;

import lab2.problem2.board.Board;

public class King extends Piece {
	
	public King(Position a, char color) {
        super(a, color);
    }
	
	@Override
	public boolean isLegalMove(Position b, Board board) {
		return (Math.abs(a.getRow() - b.getRow()) <= 1 && Math.abs(a.getCol() - b.getCol()) <= 1) 
				&& !(Math.abs(a.getRow() - b.getRow()) == 0 && Math.abs(a.getCol() - b.getCol()) == 0);
	}
}
