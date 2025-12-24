package factory;

public class BlackKnight extends ChessPiece{
    BlackKnight(){}

    @Override
    public char getNotation() {
        return 'n';
    }

    @Override
    public PieceName getName() {
        return PieceName.BLACKKNIGHT;
    }

    @Override
    public PieceColor getColor() {
        return PieceColor.BLACK;
    }

}
