package testing;

import factory.Piece;
import game.Board;
import game.Cell;
import game.Game;
import game.Move;
import mediator.NullMediator;

import java.util.ArrayList;

public class Perft {
    private Board board;
    public long perftCount( long depth){
        if (depth==0)return 1;
        long count =0;

        ArrayList<Move> moves = board.getAllMoves();

        for (Move mv :moves){
            for (Cell dest: mv.squares){
                board.makeMove(mv.piece,dest,false);
                count+=perftCount(depth-1);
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

    public void generateResult(int depth, String fen){
        board = new Board(fen,new NullMediator());

        board.print();

        System.out.println(fen+"\n Node count for depth:"+depth+"\n");

        ArrayList<Move> moves = board.getAllMoves();

        long totalNodes=0;
        for (Move mv :moves){
            for (Cell dest: mv.squares){
                Cell src = mv.piece.getSquare();

                String srcname = cellToNotation(src);
                String destname = cellToNotation(dest);

                System.out.print(srcname+destname+": ");

                board.makeMove(mv.piece,dest,false);

                long x = perftCount(depth);
                System.out.print(x);
                totalNodes+=x;

                board.undoMove();
                System.out.println();

            }

        }

        System.out.println("Total nodes: "+ totalNodes);


    }


}


