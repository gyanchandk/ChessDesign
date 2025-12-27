package game;

import factory.Piece;
import factory.PieceColor;

import java.util.ArrayList;

public class Memento {
    ArrayList<Movement> movements;
    Cell enPassantSq;
    PieceColor turn;
    boolean isPromotionMove;
    boolean isManualpromotion;

    Memento(ArrayList<Movement> movements,
            PieceColor turn,Cell enPassantSq,boolean... isPromotionMove){

        this.movements = movements;
        this.turn = turn;
        this.enPassantSq = enPassantSq;

        if (isPromotionMove.length>0)
            this.isPromotionMove = isPromotionMove[0];

        if (isPromotionMove.length>1)
            this.isManualpromotion = isPromotionMove[0];
    }

    @Override
    public String toString() {
        return ("\n"+movements+" " +
                " ,enpassantSq:"+ enPassantSq+
                " ,turn:"+turn);

    }
}
