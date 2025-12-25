package game;

import factory.Piece;

import java.util.ArrayList;

public class Move {
    public Piece piece;
    public ArrayList<Cell> squares;

    public Move(Piece piece, ArrayList<Cell> squares){
        this.piece = piece;
        this.squares = squares;
    }

    @Override
    public String toString() {
        return "\nPiece:"+piece.getName()+piece.getSquare()+" ->"+squares;
    }
}
