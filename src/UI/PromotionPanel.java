package UI;

import game.Cell;
import mediator.Event;
import mediator.MediatorInterface;
import mediator.User;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TopPanel extends JPanel implements User, ActionListener {

    private JButton queen,rook,bishop,knight;
    private MediatorInterface mediator;

    TopPanel(MediatorInterface mediator){
        this.mediator = mediator;
        mediator.addUser(this);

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

        setVisible(true);


    }
    @Override
    public void sendMessage(Event event, ArrayList<Cell> squares, String msg) {
        mediator.sendMessage(this,event,squares,msg);
    }

    @Override
    public void recieveMessage(Event event, ArrayList<Cell> squares, String msg) {

    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand() == "queen"){
            sendMessage(Event.QUEEN_PROMOTION,null,null);
        }
    }
}
