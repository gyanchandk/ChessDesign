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

    public static String cellToNotation(Cell cell){
        String str="";
        str+= (char) ('a'+ cell.getY());
        str+=8- cell.getX()+"";
        return str;
    }

    public static void main(String[] args) {

        String fen = "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQqk - 1 2";
        fen = "r3k2r/p1ppqpb1/bn2pnp1/3PN3/1p2P3/2N2Q1p/PPPBBPPP/R3K2R w KQkq - 0 1"; //wikipete
        //fen ="28/2p5/3p4/KP5r/1R3p1k/8/4P1P1/8 w - - 0 1 "; //position3
        //fen ="r3k2r/p1ppqpP1/bn2pnp1/3PN3/1p2P3/2N2Q1p/PPPBBPPP/R3K2R w KQkq - ";
        //fen = "r3k2r/p1ppqNb1/bn2pnp1/3P4/1p2P3/2N2Q1p/PPPBBPPP/R3K2R b KQkq - 0 1";//pos2
        //fen = "r3k2r/p1ppqpb1/bn2pnp1/3PN3/Pp2P3/2N2Q1p/1PPBBPPP/R3K2R b KQkq a3 0 1";//a2a4 move
        //fen = "r3k2r/p1ppqpb1/bn2pnp1/3PN3/Pp2P3/2N2Q2/1PPBBPpP/R3K2R w KQkq - 0 1";//h3g2 move

        Game game = new Game(fen);

        board = game.getBoard();


        board.print();

        ArrayList<Move> moves = board.getAllMoves();
                // board.getMovesForPieceAt(new Cell(4,1));
                //board.getAllMoves();
                //board.getMovesForPieceAt(new Cell(3,3));
       //System.out.println(moves);
        System.out.println("=====================================");


        int res=0;
        for (Move mv :moves){
            for (Cell dest: mv.squares){
                Cell src = mv.piece.getSquare();
                String srcname = cellToNotation(src);
                String destname = cellToNotation(dest);
                System.out.print(srcname+destname+": ");
                board.makeMove(mv.piece,dest);

                long x = perfttest(2);
                System.out.print(x);
                res+=x;
                board.undoMove();
                System.out.println();

            }

       }

        System.out.println("Total nodes: "+ res);




    }
}


