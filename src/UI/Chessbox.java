package UI;

import game.Cell;
import mediator.Event;
import mediator.MediatorInterface;
import mediator.User;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Chessbox extends JPanel implements User {
    private ChessSquare[][] squares = new ChessSquare[8][8];
    private MediatorInterface mediator;
    private ArrayList<Cell> highlighted =null;

    Chessbox(MediatorInterface mediator){
        this.mediator = mediator;
        setLayout(new GridLayout(8,8));
        setPreferredSize(new Dimension(300,300));

        int k=0;
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
            ChessSquare label = new ChessSquare(mediator);
            Cell id = new Cell(i,j);
            label.setId(id);

            if((i+j)%2==1){
                label.setDarkBackground();
                //label.setForeground(Color.white);
            }
            add(label);
            squares[i][j]=label;
        }
        }

        setVisible(true);
        mediator.addUser(this);
    }
    public void update(String expandedFEN){
        int k=0;
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                char notation = expandedFEN.charAt(k++);
                squares[i][j].setText(ChessUnicode.getUnicode(notation));
            }
        }

    }

    public void updateSquare(Cell cell, char notation){

    }

    @Override
    public void sendMessage(Event event, ArrayList<Cell> squares, String msg) {

    }

    private void unHighlight(){
        if (highlighted==null)return;

        for(Cell cell: highlighted){
            int x = cell.getX();
            int y = cell.getY();
            this.squares[x][y].unHighLightSquare();
        }
    }

    @Override
    public void recieveMessage(Event event, ArrayList<Cell> sq, String msg) {
        //System.out.println("msg received in chessbox:"+event);
        if (event == Event.HIGHLIGHT){

            unHighlight();

            if (sq==null)return;

            for(Cell cell: sq){
                int x = cell.getX();
                int y = cell.getY();
                this.squares[x][y].highlightSquare();
            }
            highlighted = sq;
        }

        if (event == Event.UPDATE_SQUARES && msg!=null){
            //System.out.println("event:"+event+" "+sq+" "+msg);
            for(int i=0;i<msg.length();i++){
                Cell cell = sq.get(i);
                char notation = msg.charAt(i);
                this.squares[cell.getX()][cell.getY()].setText(ChessUnicode.getUnicode(notation));
            }
        }

        if(event == Event.MAKE_MOVE){
            unHighlight();
        }
    }
}
