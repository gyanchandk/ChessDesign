package game;

import UI.Chessboard;
import config.Config;
import factory.PieceColor;
import mediator.Mediator;
import mediator.MediatorInterface;
import mediator.User;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;

public class Game {


    private Board board;
    private Chessboard chessboard;
    private MediatorInterface mediator;

    public Game(String fen){

        mediator = new Mediator();
        chessboard = new Chessboard(mediator);
        board = new Board(fen,mediator);


    }

    public Board getBoard(){
        return board;
    }

    public Chessboard getChessboard() {
        return chessboard;
    }

    public Game(){
        this(Config.getDefaultFen());
    }

}
