package factory;

public class BlackKing extends ChessPiece{
    BlackKing(){}

    @Override
    public char getNotation() {
        return 'k';
    }

    @Override
    public PieceName getName() {
        return PieceName.BLACKKING;
    }

    @Override
    public PieceColor getColor() {
        return PieceColor.BLACK;
    }

}
