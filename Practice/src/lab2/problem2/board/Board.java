package lab2.problem2.board;

import lab2.problem2.model.Position;
import lab2.problem2.model.Piece;
import lab2.problem2.model.Rook;
import lab2.problem2.model.Bishop;
import lab2.problem2.model.King;
import lab2.problem2.model.Knight;
import lab2.problem2.model.Queen;
import lab2.problem2.model.Pawn;

public class Board {
	private Piece[][] board = new Piece[8][8];
	
	public Board() {
	    board = new Piece[8][8];

	    placePiece(new Rook (new Position(0,0), 'w'), new Position(0,0));
	    placePiece(new Knight (new Position(0,1), 'w'), new Position(0,1));
	    placePiece(new Bishop (new Position(0,2), 'w'), new Position(0,2));
	    placePiece(new Queen (new Position(0,3), 'w'), new Position(0,3));
	    placePiece(new King (new Position(0,4), 'w'), new Position(0,4));
	    placePiece(new Bishop (new Position(0,5), 'w'), new Position(0,5));
	    placePiece(new Knight (new Position(0,6), 'w'), new Position(0,6));
	    placePiece(new Rook (new Position(0,7), 'w'), new Position(0,7));

	    for (int c = 0; c < 8; c++)
	        placePiece(new Pawn(new Position(1,c), 'w'), new Position(1,c));

	    placePiece(new Rook (new Position(7,7), 'b'), new Position(7,7));
	    placePiece(new Knight (new Position(7,6), 'b'), new Position(7,6));
	    placePiece(new Bishop (new Position(7,5), 'b'), new Position(7,5));
	    placePiece(new King (new Position(7,4), 'b'), new Position(7,4));
	    placePiece(new Queen (new Position(7,3), 'b'), new Position(7,3));
	    placePiece(new Bishop (new Position(7,2), 'b'), new Position(7,2));
	    placePiece(new Knight (new Position(7,1), 'b'), new Position(7,1));
	    placePiece(new Rook (new Position(7,0), 'b'), new Position(7,0));
	    
	    for (int c = 0; c < 8; c++)
	        placePiece(new Pawn(new Position(6,c), 'b'), new Position(6,c));
	}
	
	public boolean isEmpty(Position b) { // b - destination
        return getPieceAt(b) == null;
    }
	
	public Piece getPieceAt(Position b) {
        if (b.getRow() < 0 || b.getRow() > 7 || b.getCol() < 0 || b.getCol() > 7) {
            return null;
        }
        return board[b.getRow()][b.getCol()];
    }
	
	public void placePiece(Piece piece, Position b) {
		if (b.getRow() < 0 || b.getRow() > 7 || b.getCol() < 0 || b.getCol() > 7) {
            return;
        }
        board[b.getRow()][b.getCol()] = piece;

        piece.a = b; // a - current
	}
	
	public void drawBoard() {
	    for (int r = 7; r >= 0; r--) { 
	        System.out.print((r+1) + " ");
	        for (int c = 0; c < 8; c++) {
	            Piece p = board[r][c];
	            if (p == null) {
	                System.out.print(". ");
	            } else {
	                char sym = getSymbol(p);
	                System.out.print( (p.getColor()=='w' ? Character.toUpperCase(sym) : sym) + " " );
	            }
	        }
	        System.out.println();
	    }
	    System.out.println("  a b c d e f g h");
	}

	private char getSymbol(Piece p) {
	    if (p instanceof King) return 'k';
	    if (p instanceof Queen) return 'q';
	    if (p instanceof Rook) return 'r';
	    if (p instanceof Bishop) return 'b';
	    if (p instanceof Knight) return 'n';
	    if (p instanceof Pawn) return 'p';
	    return '?';
	}
}
