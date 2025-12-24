package testing;

import factory.Piece;
import game.Board;
import game.Cell;
import game.Game;
import game.Move;

import java.util.ArrayList;

public class Perft {
    static Board board;
    static long perfttest( long depth){
        if (depth==0)return 1;
        long count =0;
        ArrayList<Move> moves = board.getAllMoves();

        for (Move mv :moves){
            for (Cell dest: mv.squares){
                board.makeMove(mv.piece,dest);
                count+=perfttest(depth-1);
                board.undoMove();
            }
        }

        return count;
    }
    public static void main(String[] args) {

        String fen = "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQqk - 1 2";
        //fen = "r3k2r/p1ppqpb1/bn2pnp1/3PN3/1p2P3/2N2Q1p/PPPBBPPP/R3K2R w KQkq -"; //wikipete
        fen ="28/2p5/3p4/KP5r/1R3p1k/8/4P1P1/8 w - - 0 1 "; //position3
        //fen ="r3k2r/p1ppqpP1/bn2pnp1/3PN3/1p2P3/2N2Q1p/PPPBBPPP/R3K2R w KQkq - ";
        Game game = new Game(fen);

        board = game.getBoard();
        System.out.println(perfttest(2));





    }
}


