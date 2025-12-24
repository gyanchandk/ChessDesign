package testing;

import game.Board;
import game.Game;
import game.Move;

import java.util.ArrayList;

public class Perft {
    public static void main(String[] args) {

        String fen = "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQqk - 1 2";
        fen ="2kr3r/p1ppqpb1/bn2Qnp1/3PN3/1p2P3/2N5/PPPBBPPP/R3K2R b KQ - 3 2"; //44
        fen ="rnb2k1r/pp1Pbppp/2p5/q7/2B5/8/PPPQNnPP/RNB1K2R w KQ - 3 9";
        fen = "r3k2r/p1ppqpb1/bn2pnp1/3PN3/1p2P3/2N2Q1p/PPPBBPPP/R3K2R w KQkq - 0 1";//kwp
        fen = "r3k2r/p1ppqNb1/bn2pnp1/3P4/1p2P3/2N2Q1p/PPPBBPPP/R3K2R b KQkq - 0 1"; //pos 2
        Game game = new Game(fen);

//        Board board = game.getBoard();
//
//        ArrayList<Move> moves = board.getAllMoves();
//        int count =0;
//        for (Move mv :moves){
//            count+= mv.squares.size();
//        }
//        System.out.println("Move count:"+count);

    }
}


