package UI;

import game.Cell;
import game.Middleware;
import mediator.Event;
import mediator.MediatorInterface;
import mediator.User;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.IllegalFormatCodePointException;

public class Chessbox extends JPanel implements User{
    private ChessSquare[][] squares = new ChessSquare[8][8];
    private MediatorInterface mediator;
    private ArrayList<Cell> highlighted =null;

    Chessbox(MediatorInterface mediator){
        this.mediator = mediator;
        mediator.addUser(this);

        setLayout(new GridLayout(8,8));
        setPreferredSize(new Dimension(300,300));

        int k=0;
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
            ChessSquare label = new ChessSquare(mediator,this);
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

    public void squareClicked(ChessSquare clickedSquare){

        ArrayList<Cell> squares = new ArrayList<>();
        squares.add(clickedSquare.getId());

        if (clickedSquare.getIsPartOfHint()){
            sendMessage(Event.MAKE_MOVE,squares,null);
            unHighlight();
            return;
        }

        sendMessage(Event.SQUARE_CLICKED,squares,null);
    }


    public void unHighlight(){
        if (highlighted==null)return;

        for(Cell cell: highlighted){
            int x = cell.getX();
            int y = cell.getY();
            this.squares[x][y].unHighLightSquare();
        }
    }

    public void hightLight(ArrayList<Cell> sq){

        for(Cell cell: sq){
            int x = cell.getX();
            int y = cell.getY();
            this.squares[x][y].highlightSquare();
        }
        highlighted = sq;

    }

    public void updateSquares(ArrayList<Cell> sq, String msg){

        for(int i=0;i<msg.length();i++){
            Cell cell = sq.get(i);
            char notation = msg.charAt(i);

            this.squares[cell.getX()][cell.getY()].setText(ChessUnicode.getUnicode(notation));

        }

    }

    public void popPromotingOptions(Cell promotingSq){
        ChessSquare cs = this.squares[promotingSq.getX()][promotingSq.getY()];

        if (promotingSq.getX()== 0){
            cs.showWhitePromotionPopup();
        }else {
            cs.showBlackPromotionPopup();
        }
    }

    @Override
    public void sendMessage(Event event, ArrayList<Cell> squares, String msg) {
        mediator.sendMessage(this,event,squares,msg);
    }

    @Override
    public void recieveMessage(Event event, ArrayList<Cell> squares, String msg) {
        if(event == Event.UPDATE_WITH_FEN){
            String fen = msg;
            fen = Middleware.expandFEN(fen);
            update(fen);
        }

        else if (event == Event.HIGHLIGHT){
            unHighlight();
            if (squares==null)return;
            hightLight(squares);
        }
        else if (event == Event.UPDATE_SQUARES && msg!=null){
            updateSquares(squares,msg);
            unHighlight();
        }
        else if (event == Event.SHOW_PROMOTION_POPUP){
            Cell promotingSq = squares.get(0);
            popPromotingOptions(promotingSq);
        }
        else if (event == Event.GAME_OVER){
            showGameOverMsg(msg);
        }
    }

    public void showGameOverMsg(String gameOverMsg){
        JLabel msg = new JLabel("GAME OVER");
        msg.setFont(new Font("Serif" ,Font.BOLD,30));
        msg.setForeground(Color.WHITE);
        msg.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel reason = new JLabel(gameOverMsg);
        reason.setForeground(Color.WHITE);
        reason.setFont(new Font("Serif" ,Font.BOLD,15));
        reason.setHorizontalAlignment(SwingConstants.CENTER);

        JDialog dialog = new JDialog();
        dialog.setModal(false);
        dialog.setUndecorated(true);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2,1));
        panel.setBackground(Color.DARK_GRAY);
        panel.setForeground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("GAME OVER"));

        panel.add(msg);
        panel.add(reason);

        dialog.add(panel);

        dialog.setSize(300,200);
        ChessSquare centerSquare = squares[3][3];
        dialog.setLocation(centerSquare.getX(),centerSquare.getY());

        dialog.setVisible(true);

    }
}
