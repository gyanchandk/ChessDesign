package UI;

import clock.ClockConfig;
import game.Cell;
import mediator.Event;
import mediator.MediatorInterface;
import mediator.User;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ClockPanel extends JPanel implements User {
    private JLabel whiteTime, blackTime;
    private JLabel whitePlayer,blackPlayer;
    private MediatorInterface mediator;

    ClockPanel(MediatorInterface mediator){
        this.mediator = mediator;
        mediator.addUser(this);


        setLayout(new GridLayout(4,1));

        blackPlayer = new JLabel("PLAYER B");
        blackPlayer.setHorizontalAlignment(SwingConstants.CENTER);
        blackPlayer.setForeground(Color.white);
        add(blackPlayer);

        blackTime = createTimerLabel(SwingConstants.BOTTOM,Color.BLACK,Color.WHITE);
        whiteTime = createTimerLabel(SwingConstants.TOP,Color.WHITE,Color.BLACK);


        whitePlayer = new JLabel("PLAYER A");
        whitePlayer.setHorizontalAlignment(SwingConstants.CENTER);
        whitePlayer.setForeground(Color.white);
        add(whitePlayer);

        setBackground(Color.darkGray);
        setVisible(true);
    }

    private JLabel createTimerLabel(int vertical,Color bg,Color fg){
        JLabel label = new JLabel("00:00");
        label.setFont(new Font("Serif" ,Font.BOLD,30));
        label.setBackground(bg);
        label.setForeground(fg);
        label.setVerticalAlignment(vertical);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setOpaque(true);

        add(label);
        return label;
    }

    @Override
    public void sendMessage(Event event, ArrayList<Cell> squares, String msg) {

    }

    @Override
    public void recieveMessage(Event event, ArrayList<Cell> squares, String msg) {
        if (event == Event.SET_TIME){
            String str[] = msg.split(",");

            long wTime = Long.parseLong(str[1]);
            long bTime = Long.parseLong(str[2]);

            whiteTime.setText(convert(wTime));
            //System.out.println("time set to:"+convert(wTime)+" ,"+convert(bTime));
            blackTime.setText(convert(bTime));


        }

        if (event == Event.GAME_OVER){

        }


    }


    public String convert(long milliseconds){
        long minutes = (milliseconds/1000)/60;
        long seconds =(milliseconds/1000)%60;
        long ms = milliseconds %1000;

        return String.format("%02d:%02d",minutes,seconds);
    }
}
