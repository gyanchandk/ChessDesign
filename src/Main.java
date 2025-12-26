
import factory.Factory;
import factory.Piece;
import factory.PieceColor;
import game.Cell;
import game.Game;
import game.Memento;
import game.Movement;
import testing.Perft;

import java.util.ArrayList;

public class Main {

    static int visited[][] = new int[8][8];
    static int maxcount = 0;
    public static boolean isValid(int x,int y){
        //System.out.println("called for  "+x+" "+y);
        return (x >=0 && x<8 && y>=0 && y<8);
    }

    public static ArrayList<Cell> getMoves(int x,int y) {
        ArrayList<Cell> squares = new ArrayList<>();
        int xOffset[] = {-2, -2, -1, -1, 1, 1, 2, 2};
        int yOffset[] = {-1, 1, -2, 2, -2, 2, -1, 1};

        int nextX, nextY;

        for (int i = 0; i < 8; i++) {
            nextX = x + xOffset[i];
            nextY = y + yOffset[i];

            if (isValid(nextX, nextY) && visited[nextX][nextY]==-1)
                squares.add(new Cell(nextX,nextY));

        }

        return squares;
    }

    public static  boolean  knightDance(int count,Cell current){
        if (maxcount<count){
            maxcount = count;
            System.out.println(maxcount);
        }
        if (count==64){
            System.out.println("=========================i found the solution");
            return true;
        }
        ArrayList<Cell> moves = getMoves(current.getX(), current.getY());



        for (Cell mv:moves){
            visited[mv.getX()][mv.getY()]=count;
            if(knightDance(count+1,new Cell(mv.getX(),mv.getY()))){
                return true;
            }

            visited[mv.getX()][mv.getY()]=-1;

        }
        return false;
    }
    public static void main(String[] args) {

        String fen = "r3k2r/p1ppqpb1/bn2pnp1/3PN3/1p2P3/2N2Q1p/PPPBBPPP/R3K2R w KQkq - 0 1"; //wikipete


        Perft perft = new Perft();
        perft.generateResult(2,fen);





    }
}