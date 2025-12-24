package factory;

public class WhiteRook extends ChessPiece{
    WhiteRook(){}

    public void getMoves(){

    }

    @Override
    public char getNotation() {
        return 'R';
    }

    @Override
    public PieceName getName() {
        return PieceName.WHITEROOK;
    }

    @Override
    public PieceColor getColor() {
        return PieceColor.WHITE;
    }
}
