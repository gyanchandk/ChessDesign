package factory;

public class BlackPieceFactory implements PieceFactory{
    @Override
    public Piece createPawn() {
        return new BlackPawn();
    }

    @Override
    public Piece createBishop() {
        return new BlackBishop();
    }

    @Override
    public Piece createKnight() {
        return new BlackKnight();
    }

    @Override
    public Piece createRook() {
        return new BlackRook();
    }

    @Override
    public Piece createQueen() {
        return new BlackQueen();
    }

    @Override
    public Piece createKing() {
        return new BlackKing();
    }


}
