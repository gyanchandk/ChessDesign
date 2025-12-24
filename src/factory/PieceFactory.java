package factory;

public interface PieceFactory {
    Piece createPawn();
    Piece createBishop();
    Piece createKnight();
    Piece createRook();
    Piece createQueen();
    Piece createKing();

}
