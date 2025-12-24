package factory;

public class WhiteKnight extends ChessPiece{
    WhiteKnight(){}

    public void getMoves(){

    }

    @Override
    public char getNotation() {
        return 'N';
    }

    @Override
    public PieceName getName() {
        return PieceName.WHITEKNIGHT;
    }

    @Override
    public PieceColor getColor() {
        return PieceColor.WHITE;
    }
}
