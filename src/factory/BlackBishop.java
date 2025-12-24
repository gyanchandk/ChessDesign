package factory;

public class BlackBishop extends ChessPiece{
    BlackBishop(){}

    @Override
    public char getNotation() {
        return 'b';
    }

    @Override
    public PieceName getName() {
        return PieceName.BLACKBISHOP;
    }

    @Override
    public PieceColor getColor() {
        return PieceColor.BLACK;
    }

}
