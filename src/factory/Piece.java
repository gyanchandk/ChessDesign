package factory;

import game.Cell;

public interface Piece {
    void moveTo(Cell cell);
    void moveBackTo(Cell cell);
    char getNotation();
    PieceName getName();
    PieceColor getColor();
    void setSquare(Cell cell);
    Cell getSquare();
    int getMoveCount();
    void setMoveCount(int c);
    void incrementMoveCount();
    void decrementMoveCount();

}
