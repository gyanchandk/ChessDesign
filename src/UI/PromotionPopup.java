package UI;

import game.Cell;
import mediator.Event;
import mediator.MediatorInterface;
import mediator.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public abstract class PromotionPopup extends JPopupMenu implements User,  ActionListener {
    MediatorInterface mediator;
    protected JMenuItem queen, rook, bishop, knight;
    PromotionPopup(MediatorInterface mediatorInterface) {
        mediator = mediatorInterface;
        mediator.addUser(this);

        queen = createMenuItem("queen");
        rook = createMenuItem("rook");
        bishop = createMenuItem("bishop");
        knight = createMenuItem("knight");

//        queen = new JMenuItem("queen");
//        queen.setFont(new Font("Serif" ,Font.BOLD,40));
//        queen.addActionListener(this);
//        add(queen);
//
//        rook = new JMenuItem("rook");
//        rook.setFont(new Font("Serif" ,Font.BOLD,40));
//        rook.addActionListener(this);
//        add(rook);
//
//        bishop = new JMenuItem("bishop");
//        bishop.setFont(new Font("Serif" ,Font.BOLD,40));
//        bishop.addActionListener(this);
//        add(bishop);
//
//        knight = new JMenuItem("knight");
//        knight.setFont(new Font("Serif" ,Font.BOLD,40));
//        knight.addActionListener(this);
//        add(knight);
//

    }

    private JMenuItem createMenuItem(String name){
        JMenuItem item = new JMenuItem(name);
        item.setFont(new Font("Serif" ,Font.BOLD,40));
        item.addActionListener(this);
        add(item);

        return item;
    }
    @Override
    public void sendMessage(Event event, ArrayList<Cell> squares, String msg) {
        mediator.sendMessage(this,event,squares,msg);
    }

    @Override
    public void recieveMessage(Event event, ArrayList<Cell> squares, String msg) {

    }


}
