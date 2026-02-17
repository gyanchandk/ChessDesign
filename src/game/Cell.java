package game;

public class Cell {
    private int x,y;
    public char promoteTo;

    public Cell(int x,int y){
        this.x = x;
        this.y = y;
        this.promoteTo='.';

    }
    public Cell(int x,int y , char promoteTo){
        this.promoteTo = promoteTo;
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isEqualTo(Cell cell){
        return (x == cell.getX() && y==cell.getY());
    }

    public Cell clone(){
        return new Cell(x,y);
    }

    public void oneCellForward(){
         x=x-1;
    }

    public  void oneCellBackward(){
       x=x+1;
    }

    public  void twoCellForward(){
       x-=2;
    }

    public  void twoCellBackward(){
        x+=2;
    }
    public  void lDiagonal(Cell cell){
       x-=1;
       y-=1;
    }

    public  void rDiagonal(){
        x-=1;
        y+=1;
    }
    public  void lbDiagonal(){
        x+=1;
        y-=1;
    }
    public  void rbDiagonal(){
        x+=1;
        y+=1;
    }

    public  boolean isValid(){
        return (x >=0 && x<8 && y>=0 && y<8);
    }

    public String toString(){
        return "("+x+","+y+")"+promoteTo;

    }

    public static void main(String[] args) {
        Cell cell = new Cell(4,4);

        cell.oneCellForward();


    }



}
