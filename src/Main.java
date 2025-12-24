
import factory.Factory;
import factory.Piece;
import factory.PieceColor;
import game.Cell;
import game.Game;
import game.Memento;
import game.Movement;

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

        //String fen ="2r5/3pk3/8/2P5/8/2K5/8/8 w - - 5 4";
        //fen = "rnb2k1r/pp1Pbppp/2p5/q7/2B5/8/PPPQNnPP/RNB1K2R w KQ - 3 9";
        //fen = "r6r/1b4bq/8/8/8/8/6kB/R3K2R w KQ - 0 1";
        //fen = "r3k2r/p1pp1pb1/bn2Qnp1/2qPN3/1p2P3/2N5/PPPBBPPP/R3K2R b KQkq - 3 2";
        //fen = "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQqk - 1 2";

        //Game game = new Game(fen);

        for (int i=0;i<8;i++){
            System.out.println();
            for (int j=0;j<8;j++){
                System.out.print(visited[i][j]);
                visited[i][j]=-1;
            }
        }

        visited[0][0]=0;
        knightDance(1,new Cell(0,0));



    }
}