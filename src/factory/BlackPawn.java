package factory;

import game.Cell;

public class BlackPawn extends ChessPiece{

    BlackPawn(){}

    @Override
    public char getNotation() {
        return 'p';
    }

    @Override
    public PieceName getName() {
        return PieceName.BLACKPAWN;
    }

    @Override
    public PieceColor getColor() {
        return PieceColor.BLACK;
    }


}
