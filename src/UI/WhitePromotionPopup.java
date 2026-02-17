package UI;

import game.Cell;
import mediator.Event;
import mediator.MediatorInterface;

import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class WhitePromotionPopup extends PromotionPopup{

    WhitePromotionPopup(MediatorInterface mediator) {
        super(mediator);
        queen.setText(ChessUnicode.getUnicode('Q'));
        rook.setText(ChessUnicode.getUnicode('R'));
        bishop.setText(ChessUnicode.getUnicode('B'));
        knight.setText(ChessUnicode.getUnicode('N'));

    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource().equals(queen)){
            sendMessage(Event.QUEEN_PROMOTION,null,"Q");
        }else if (actionEvent.getSource().equals(rook)){
            sendMessage(Event.ROOK_PROMOTION,null,"R");
        }else if (actionEvent.getSource().equals(bishop)){
            sendMessage(Event.BISHOP_PROMOTION,null,"B");
        }else if (actionEvent.getSource().equals(knight)){
            sendMessage(Event.KNIGHT_PROMOTION,null,"N");
        }

        setVisible(false);
    }

}
