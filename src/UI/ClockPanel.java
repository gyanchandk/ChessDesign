package UI;

import game.Cell;
import mediator.Event;
import mediator.User;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ClockPanel extends JPanel implements User {
    private JLabel whiteTime, blackTime;
    private JLabel whitePlayer,blackPlayer;
    ClockPanel(){

        setLayout(new GridLayout(4,1));

        blackPlayer = new JLabel("PLAYER B");
        blackPlayer.setHorizontalAlignment(SwingConstants.CENTER);
        blackPlayer.setForeground(Color.white);
        add(blackPlayer);

        blackTime = new JLabel("10:00");
        blackTime.setFont(new Font("Serif" ,Font.BOLD,30));
        blackTime.setBackground(Color.black);
        blackTime.setForeground(Color.white);
        blackTime.setVerticalAlignment(SwingConstants.BOTTOM);
        blackTime.setHorizontalAlignment(SwingConstants.CENTER);
        blackTime.setOpaque(true);
        add(blackTime);


        whiteTime = new JLabel("10:00");
        whiteTime.setFont(new Font("Serif" ,Font.BOLD,30));
        whiteTime.setBackground(Color.white);
        whiteTime.setVerticalAlignment(SwingConstants.TOP);
        whiteTime.setHorizontalAlignment(SwingConstants.CENTER);
        whiteTime.setOpaque(true);
        add(whiteTime);

        whitePlayer = new JLabel("PLAYER A");
        whitePlayer.setHorizontalAlignment(SwingConstants.CENTER);
        whitePlayer.setForeground(Color.white);
        add(whitePlayer);

        setBackground(Color.darkGray);
        setVisible(true);
    }

    @Override
    public void sendMessage(Event event, ArrayList<Cell> squares, String msg) {

    }

    @Override
    public void recieveMessage(Event event, ArrayList<Cell> squares, String msg) {

    }
}
