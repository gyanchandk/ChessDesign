package game;

import UI.Chessboard;
import factory.PieceColor;
import mediator.Mediator;
import mediator.MediatorInterface;
import mediator.User;

import java.util.Arrays;
import java.util.List;

public class Game {


    private Board board;
    private Chessboard chessboard;
    private MoveRecorder moveRecorder;
    private MediatorInterface mediator;

    public Game(String fen){

        mediator = new Mediator();

        chessboard = new Chessboard(mediator);
        board = new Board(this,fen ,mediator);

        moveRecorder = new MoveRecorder();
        board.addMoveRecorder(moveRecorder);

    }

    public Board getBoard(){
        return board;
    }





}
