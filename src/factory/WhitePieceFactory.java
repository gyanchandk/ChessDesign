package factory;

public class WhitePieceFactory implements PieceFactory{
    @Override
    public Piece createPawn() {
        return new WhitePawn();
    }

    @Override
    public Piece createBishop() {
        return new WhiteBishop();
    }

    @Override
    public Piece createKnight() {
        return new WhiteKnight();
    }

    @Override
    public Piece createRook() {
        return new WhiteRook();
    }

    @Override
    public Piece createQueen() {
        return new WhiteQueen();
    }

    @Override
    public Piece createKing() {
        return new WhiteKing();
    }


}
