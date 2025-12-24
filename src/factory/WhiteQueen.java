package factory;

public class WhiteQueen extends ChessPiece{
    WhiteQueen(){}

    public void getMoves(){

    }

    @Override
    public char getNotation() {
        return 'Q';
    }

    @Override
    public PieceName getName() {
        return PieceName.WHITEQUEEN;
    }

    @Override
    public PieceColor getColor() {
        return PieceColor.WHITE;
    }
}
