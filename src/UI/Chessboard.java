package UI;

import game.Cell;
import game.Middleware;
import mediator.Event;
import mediator.MediatorInterface;
import mediator.User;


import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Chessboard extends JFrame {
    private MediatorInterface mediator;
    private Chessbox chessbox;
    private MenuPanel menuPanel;
    private ClockPanel clockPanel;

    public Chessboard(MediatorInterface mediator){
        this.mediator = mediator;

        setSize(600,600);

        chessbox = new Chessbox(mediator);
        add(chessbox,BorderLayout.CENTER);

        clockPanel = new ClockPanel();
        add(clockPanel,BorderLayout.EAST);

        menuPanel = new MenuPanel(mediator);
        add(menuPanel,BorderLayout.SOUTH);



        setVisible(true);





    }

}
