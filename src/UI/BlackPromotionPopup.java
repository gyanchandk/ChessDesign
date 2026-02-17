package UI;

import game.Cell;
import mediator.Event;
import mediator.MediatorInterface;
import mediator.User;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class BlackPromotionPopup extends PromotionPopup{

    BlackPromotionPopup(MediatorInterface mediator) {
        super(mediator);
        queen.setText(ChessUnicode.getUnicode('q'));
        rook.setText(ChessUnicode.getUnicode('r'));
        bishop.setText(ChessUnicode.getUnicode('b'));
        knight.setText(ChessUnicode.getUnicode('n'));

    }


    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource().equals(queen)){
            sendMessage(Event.QUEEN_PROMOTION,null,"q");
        }else if (actionEvent.getSource().equals(rook)){
            sendMessage(Event.ROOK_PROMOTION,null,"r");
        }else if (actionEvent.getSource().equals(bishop)){
            sendMessage(Event.BISHOP_PROMOTION,null,"b");
        }else if (actionEvent.getSource().equals(knight)){
            sendMessage(Event.KNIGHT_PROMOTION,null,"n");
        }

        setVisible(false);
    }



}
