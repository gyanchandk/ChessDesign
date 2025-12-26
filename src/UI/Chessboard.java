package UI;

import game.Cell;
import game.Middleware;
import mediator.Event;
import mediator.MediatorInterface;
import mediator.User;


import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Chessboard extends JFrame  implements User {
    private MediatorInterface mediator;
    private Chessbox chessbox;
    private MenuPanel menuPanel;
    private ClockPanel clockPanel;
    private PromotionPanel whitePromotionPanel,blackPromotionPanel;

    public Chessboard(MediatorInterface mediator){
        this.mediator = mediator;
        mediator.addUser(this);

        setSize(600,600);

        chessbox = new Chessbox(mediator);
        add(chessbox,BorderLayout.CENTER);

        clockPanel = new ClockPanel();
        add(clockPanel,BorderLayout.EAST);

        menuPanel = new MenuPanel(mediator);
        add(menuPanel,BorderLayout.SOUTH);

        whitePromotionPanel = new WhitePromotionPanel(mediator);
        add(whitePromotionPanel,BorderLayout.NORTH);

        blackPromotionPanel = new BlackPromotionPanel(mediator);
        add(blackPromotionPanel,BorderLayout.SOUTH);


        setVisible(true);





    }

    @Override
    public void sendMessage(Event event, ArrayList<Cell> squares, String msg) {

    }

    @Override
    public void recieveMessage(Event event, ArrayList<Cell> squares, String msg) {

        if(event == Event.UPDATE_WITH_FEN){
            String fen = msg;
            fen = Middleware.expandFEN(fen);
            chessbox.update(fen);
        }
        //String perftData.txt = "r6r/1b2k1bq/8/8/7B/8/8/R3K2R";

    }
}
