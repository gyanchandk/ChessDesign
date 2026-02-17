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

public abstract class PromotionPopup extends JDialog implements User,  ActionListener {
    MediatorInterface mediator;
    protected JMenuItem queen, rook, bishop, knight;
    PromotionPopup(MediatorInterface mediatorInterface) {
        mediator = mediatorInterface;
        mediator.addUser(this);

        setModal(true);
        setUndecorated(true);

        JPanel panel = new JPanel();

        queen = createMenuItem("queen");
        rook = createMenuItem("rook");
        bishop = createMenuItem("bishop");
        knight = createMenuItem("knight");

        panel.add(queen);
        panel.add(rook);
        panel.add(bishop);
        panel.add(knight);

        add(panel);

        setSize(50,300);

    }

    private JMenuItem createMenuItem(String name){
        JMenuItem item = new JMenuItem(name);
        item.setFont(new Font("Serif" ,Font.BOLD,40));
        item.addActionListener(this);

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
