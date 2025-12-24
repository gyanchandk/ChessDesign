package UI;

import game.Cell;
import mediator.Event;
import mediator.MediatorInterface;

import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class BlackPromotionPanel extends PromotionPanel{
    BlackPromotionPanel(MediatorInterface mediator) {
        super(mediator);
        queen.setText(ChessUnicode.getUnicode('q'));
        rook.setText(ChessUnicode.getUnicode('r'));
        bishop.setText(ChessUnicode.getUnicode('b'));
        knight.setText(ChessUnicode.getUnicode('n'));

        setVisible(false);
    }

    @Override
    public void recieveMessage(Event event, ArrayList<Cell> squares, String msg) {
        if (event == Event.SHOW_BLACK_PROMOTION_PANEL){
            setVisible(true);
        }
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
