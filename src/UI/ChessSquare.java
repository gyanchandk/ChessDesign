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
    private Chessbox chessbox;
    private Cell id;
    private MediatorInterface mediator;
    private boolean isPartOfHint=false;
    private JDialog whitePromotionPopup,blackPromotionPopup;

    ChessSquare(MediatorInterface mediator,Chessbox cb) {
        chessbox = cb;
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

    public Cell getId() {
        return id;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        chessbox.squareClicked(this);

    }

    public boolean getIsPartOfHint(){
        return isPartOfHint;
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

    }

    public void showWhitePromotionPopup(){
        whitePromotionPopup.setLocation(this.getX(),this.getY());
        whitePromotionPopup.setVisible(true);
    }

    public void showBlackPromotionPopup(){
        blackPromotionPopup.setLocation(this.getX(),this.getY());
        blackPromotionPopup.setVisible(true);
    }

    @Override
    public void recieveMessage(Event event, ArrayList<Cell> squares, String msg) {

    }
}
