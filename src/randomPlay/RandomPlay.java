package randomPlay;

import factory.Piece;
import game.Board;
import game.Cell;
import game.Game;
import game.Move;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ForkJoinPool;

public class RandomPlay {
    private static Board board;

    public static  void playRandom(Game game){
        board = game.getBoard();

       ArrayList<Move> moves;
       Random random = new Random();

       int count=0;
        while (true){
            moves = board.getAllMoves();
            //System.out.println("moves.size:"+moves.size());

            Move move;
            do {
                int moveIndex = random.nextInt(moves.size());
                 move= moves.get(moveIndex);
            }while (move.squares.size()<1);


            Piece piece = move.piece;

            //System.out.println("move.squares.size:"+move.squares.size());
            int destIndex = random.nextInt(move.squares.size());
            Cell dest = move.squares.get(destIndex);

            board.makeMove(piece,dest);

            System.out.println(count++);

            if (board.isNoMoveForOpponent()){
                board.print();
                System.out.println("!!!!NO MOVE FOR OPPONENT: GAME OVER !!!!");
                break;
            }
        }
    }


    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {

                Game game = new Game();
                playRandom(game);

            }
        });

    }
}
