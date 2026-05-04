package lab2.problem2.board;

//import lab2.problem2.model.Position;
//import lab2.problem2.model.Piece;
//import lab2.problem2.model.Rook;
//import lab2.problem2.model.Bishop;
//import lab2.problem2.model.King;
//import lab2.problem2.model.Knight;
//import lab2.problem2.model.Queen;
//import lab2.problem2.model.Pawn;

public class BoardMain {
	
	public static void main(String args[]) {
		Board board = new Board();

		//Position p1 = new Position(0,0);
		//Position p2 = new Position(1,2);

		//Piece rook = new Rook(p1, 'w');
		//Piece knight = new Knight(p2, 'w');
		
		board.drawBoard();
	}
}
