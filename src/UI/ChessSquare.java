package UI;

import game.Board;
import game.Cell;
import mediator.Event;
import mediator.MediatorInterface;
import mediator.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

public class ChessSquare extends JLabel implements MouseListener, User {
    private Cell id;
    private MediatorInterface mediator;
    private boolean isPartOfHint=false;
    private JPopupMenu whitePromotionPopup,blackPromotionPopup;
    ChessSquare(MediatorInterface mediator) {
        this.mediator = mediator;
        setFont(new Font("Serif" ,Font.BOLD,50));
        setOpaque(true);
        setHorizontalAlignment(SwingConstants.CENTER);
        setVerticalAlignment(SwingConstants.CENTER);
        addMouseListener(this );

        whitePromotionPopup = new WhitePromotionPopup(mediator);
        blackPromotionPopup = new BlackPromotionPopup(mediator);


    }

    public void setId(Cell id) {
        this.id = id;
    }

    public void setDarkBackground(){
        setBackground(Color.LIGHT_GRAY);
    }

    public void highlightSquare(){
        setBorder(BorderFactory.createLineBorder(Color.green,3));
        isPartOfHint =true;
    }

    public void unHighLightSquare(){
        setBorder(null);
        isPartOfHint = false;

    }
    public void setPartOfHint(boolean flag){
        isPartOfHint = flag;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        ArrayList<Cell> square = new ArrayList<>();
        square.add(id);


        if (!isPartOfHint)
            System.out.println("clicked square:"+square.get(0));
            sendMessage(Event.SQUARE_CLICKED,square,null);

        if (isPartOfHint){
            sendMessage(Event.MAKE_MOVE,square,null);
        }
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {

    }

    @Override
    public void sendMessage(Event event, ArrayList<Cell> squares, String msg) {
        mediator.sendMessage(this,event,squares,msg);
    }

    @Override
    public void recieveMessage(Event event, ArrayList<Cell> squares, String msg) {
        if (event==Event.SHOW_WHITE_PROMOTION_POPUP){
            whitePromotionPopup.show(this,0,0);
        }
        else if (event==Event.SHOW_BLACK_PROMOTION_POPUP) {
            blackPromotionPopup.show(this,0,0);
        }
    }
}
