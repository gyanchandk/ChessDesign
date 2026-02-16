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

public class MenuPanel extends JPanel implements ActionListener, User {

    private JButton undoBtn;
    private MediatorInterface mediator;

    MenuPanel(MediatorInterface mediator){
        this.mediator = mediator;
        mediator.addUser(this);

        undoBtn = new JButton("Undo");
        undoBtn.addActionListener(this);
        add(undoBtn);

//        JLabel label = new JLabel("\u2654");
//        label.setForeground(Color.white);
//        label.setBackground(Color.BLACK);
//        label.setFont(new Font("Serif" ,Font.BOLD,50));
//        label.setOpaque(true);
//        add(label);

        setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand() == "Undo") {
            sendMessage(Event.UNDO_MOVE,null,null);
        }
    }

    @Override
    public void sendMessage(Event event, ArrayList<Cell> squares, String msg) {
        mediator.sendMessage(this,event,null,null);
    }

    @Override
    public void recieveMessage(Event event, ArrayList<Cell> squares, String msg) {

    }
}
