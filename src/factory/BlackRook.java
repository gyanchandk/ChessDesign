package factory;

public class BlackRook extends ChessPiece{
    BlackRook(){}

    @Override
    public char getNotation() {
        return 'r';
    }

    @Override
    public PieceName getName() {
        return PieceName.BLACKROOK;
    }

    @Override
    public PieceColor getColor() {
        return PieceColor.BLACK;
    }

}
