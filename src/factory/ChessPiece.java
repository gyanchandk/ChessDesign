package factory;

import game.Cell;

public abstract class ChessPiece implements Piece{
    int moveCount=0;
    Cell square;

    @Override
    public void moveTo(Cell cell) {

    }


    @Override
    public void moveBackTo(Cell cell) {

    }

    public int getMoveCount(){
        return moveCount;
    }

    @Override
    public void setMoveCount(int moveCount) {
        this.moveCount = moveCount;
    }

    @Override
    public void decrementMoveCount() {
        moveCount--;
    }

    @Override
    public void incrementMoveCount() {
        moveCount++;
    }

    @Override
    public void setSquare(Cell cell) {
        square = cell;
    }

    @Override
    public Cell getSquare() {
        return square;
    }
}
