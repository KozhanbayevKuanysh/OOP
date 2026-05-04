package lab2.problem2.model;

import lab2.problem2.board.Board;

public class Queen extends Piece {
	
	public Queen(Position a, char color) {
        super(a, color);
    }
	
	@Override
	public boolean isLegalMove(Position b, Board board) {
		return (Math.abs(a.getRow() - b.getRow()) == Math.abs(a.getCol() - b.getCol())
				|| a.getRow() == b.getRow()
				|| a.getCol() == b.getCol()) 
				&& !a.equals(b);
	}
}
