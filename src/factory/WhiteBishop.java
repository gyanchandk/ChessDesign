package factory;

public class WhiteBishop extends ChessPiece{

    WhiteBishop(){}

    public void getMoves(){

    }

    @Override
    public char getNotation() {
        return 'B';
    }

    @Override
    public PieceName getName() {
        return PieceName.WHITEBISHOP;
    }

    @Override
    public PieceColor getColor() {
        return PieceColor.WHITE;
    }
}
