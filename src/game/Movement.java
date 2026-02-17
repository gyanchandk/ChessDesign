package game;

import factory.Piece;

public class Movement {
    public Cell cell;
    public Piece before,after;
    boolean isCapturingCell;
    public Movement(Cell cell, Piece before, Piece after){
        this.cell = cell;
        this.before = before;
        this.after = after;
        this.isCapturingCell = false;
    }

    public Movement(Cell cell, Piece before, Piece after, boolean isCapturingCell){
        this.cell = cell;
        this.before = before;
        this.after = after;
        this.isCapturingCell = isCapturingCell;
    }

    @Override
    public String toString() {
        return ("Sq:"+cell+ "{before:"+before.getNotation()+"},{after:"+after.getNotation()+"}");
    }
}
