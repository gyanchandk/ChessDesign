package factory;

public class BlackQueen extends ChessPiece{
    BlackQueen(){}

    @Override
    public char getNotation() {
        return 'q';
    }

    @Override
    public PieceName getName() {
        return PieceName.BLACKQUEEN;
    }

    @Override
    public PieceColor getColor() {
        return PieceColor.BLACK;
    }

}
