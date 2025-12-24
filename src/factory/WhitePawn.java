package factory;

import game.Cell;
import game.MoveService;

public class  WhitePawn extends ChessPiece{

    WhitePawn(){}

    public void getMoves(){

    }

    @Override
    public char getNotation() {
        return 'P';
    }

    @Override
    public PieceName getName() {
        return PieceName.WHITEPAWN;
    }

    @Override
    public PieceColor getColor() {
        return PieceColor.WHITE;
    }

}
