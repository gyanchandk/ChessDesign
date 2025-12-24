package factory;

import game.Cell;

public interface Pawn extends Piece {
    public void moveTo(Cell cell);
}
