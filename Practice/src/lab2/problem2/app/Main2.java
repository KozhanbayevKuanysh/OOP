package lab2.problem2.app;

import lab2.problem2.model.Position;
import lab2.problem2.model.Piece;
import lab2.problem2.model.Rook;
import lab2.problem2.model.Bishop;
import lab2.problem2.model.King;
import lab2.problem2.model.Knight;
import lab2.problem2.model.Queen;
import lab2.problem2.model.Pawn;
import lab2.problem2.board.Board;


public class Main2 {
	public static void main(String args[]) {
		Board board = new Board();
		Position start = new Position(0,0);
		Piece rook = new Rook(start, 'b');
		Piece bishop = new Bishop(start, 'b');
		Piece king = new King(start, 'b');
		Piece knight = new Knight(start, 'b');
		Piece queen = new Queen(start, 'b');
		Piece pawn = new Pawn(start, 'b');
		
		Position bishopMove = new Position(2, 2); 
		System.out.println(bishop.isLegalMove(bishopMove, board));
		
		Position rookMove = new Position(0,5); 
		System.out.println(rook.isLegalMove(rookMove, board));
		
		Position kingMove = new Position(1,1);
		System.out.println(king.isLegalMove(kingMove, board));

		Position knightMove = new Position(2,1);
		System.out.println(knight.isLegalMove(knightMove, board));
		
		Position queenMove = new Position(0,5);
		System.out.println(queen.isLegalMove(queenMove, board));
		
		Position pawnMove = new Position(1,0);
		System.out.println(pawn.isLegalMove(pawnMove, board));
	}
}