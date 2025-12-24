package factory;

import game.Cell;

public class NoPiece extends ChessPiece{
    @Override
    public void moveTo(Cell cell) {
        return;
    }

    @Override
    public void moveBackTo(Cell cell) {

    }

    @Override
    public char getNotation() {
        return '.';
    }

    @Override
    public PieceName getName() {
        return PieceName.NULLPIECE;
    }

    public PieceColor getColor(){
        return PieceColor.NONE;
    }

    @Override
    public void setSquare(Cell cell) {

    }

    @Override
    public Cell getSquare() {
        return null;
    }

    @Override
    public int getMoveCount() {
        return 0;
    }
}
