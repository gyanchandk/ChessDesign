package game;

import factory.Piece;

public class Movement {
    public Cell cell;
    public Piece before,after;
    public Movement(Cell cell, Piece before, Piece after){
        this.cell = cell;
        this.before = before;
        this.after = after;
    }

    @Override
    public String toString() {
        return ("Sq:"+cell+ "{before:"+before.getNotation()+"},{after:"+after.getNotation()+"}");
    }
}
