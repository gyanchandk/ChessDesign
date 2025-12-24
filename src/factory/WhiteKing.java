package factory;

public class WhiteKing extends ChessPiece{
    WhiteKing(){}

    public void getMoves(){

    }

    @Override
    public char getNotation() {
        return 'K';
    }

    @Override
    public PieceName getName() {
        return PieceName.WHITEKING;
    }

    @Override
    public PieceColor getColor() {
        return PieceColor.WHITE;
    }
}
