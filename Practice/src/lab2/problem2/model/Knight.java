package lab2.problem2.model;

import lab2.problem2.board.Board;

public class Knight extends Piece {
	
	public Knight(Position a, char color) {
        super(a, color);
    }
	
	@Override
	public boolean isLegalMove(Position b, Board board) {
		return (Math.abs(a.getRow() - b.getRow()) == 2 && Math.abs(a.getCol() - b.getCol()) == 1)
				|| 	(Math.abs(a.getRow() - b.getRow()) == 1 && Math.abs(a.getCol() - b.getCol()) == 2);
	}
}
