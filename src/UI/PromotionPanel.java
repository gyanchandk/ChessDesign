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

public abstract class PromotionPanel extends JPanel implements User, ActionListener {

    protected JButton queen, rook, bishop, knight;
    private MediatorInterface mediator;

    PromotionPanel(MediatorInterface mediator) {
        this.mediator = mediator;
        mediator.addUser(this);
        setFont(new Font("Serif", Font.BOLD, 50));
        queen = new JButton("Queen");
        queen.addActionListener(this);

        add(queen);

        rook = new JButton("rook");
        rook.addActionListener(this);
        add(rook);

        bishop = new JButton("bishop");
        bishop.addActionListener(this);
        add(bishop);

        knight = new JButton("knight");
        knight.addActionListener(this);
        add(knight);


    }

    @Override
    public void sendMessage(Event event, ArrayList<Cell> squares, String msg) {
        mediator.sendMessage(this, event, squares, msg);
    }
}



