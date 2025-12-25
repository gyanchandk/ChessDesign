package game;

import factory.*;

import java.util.ArrayList;

public class MoveService {

    private Board board;
    MoveService(Board board){
        this.board = board;
    }

    public  boolean isValid(int x,int y){
        //System.out.println("called for  "+x+" "+y);
        return (x >=0 && x<8 && y>=0 && y<8);
    }


    private boolean isNonePieceAt(int x,int y){

        if(!isValid(x,y))return false;

        PieceColor currentColor = board.pieceColorAt(x,y);

        if(currentColor==PieceColor.NONE)return true;

        return false;
    }

    private boolean isOpponentPieceAt(int x,int y,PieceColor color){

        if(!isValid(x,y))return false;

        PieceColor currentColor = board.pieceColorAt(x,y);

        if(currentColor!=PieceColor.NONE && currentColor!=color)return true;

        return false;
    }

    public ArrayList<Cell> getPawnMoves(Piece piece){
        if(piece.getColor()==PieceColor.WHITE){
            return getWhitePawnMoves(piece);
        }
        return getBlackPawnMoves(piece);
    }

    private void handlePromotion(ArrayList<Cell> squares,int x,int y){

        //TODO: as of now do nothing

        if ( x==0){
            squares.add(new Cell(x,y,'Q'));
            squares.add(new Cell(x,y,'R'));
            squares.add(new Cell(x,y,'N'));
            squares.add(new Cell(x,y,'B'));
        }
        else if(x==7){
            squares.add(new Cell(x,y,'q'));
            squares.add(new Cell(x,y,'r'));
            squares.add(new Cell(x,y,'b'));
            squares.add(new Cell(x,y,'n'));
        }
    }

    private ArrayList<Cell> getWhitePawnMoves(Piece piece){
        ArrayList<Cell> squares = new ArrayList<>();
        int x = piece.getSquare().getX();
        int y = piece.getSquare().getY();

        boolean oneAhead=false;
        //one move ahead
        if(isNonePieceAt(x-1,y)){
            oneAhead=true;

            if ((x-1)!=0)
                squares.add(new Cell(x-1,y));
            else
                handlePromotion(squares,x-1,y);
        }

        //two move ahead
        boolean isInSecondRank = piece.getSquare().getX()==6 ? true :false;
        if(isNonePieceAt(x-2,y) && oneAhead && isInSecondRank ){
            squares.add(new Cell(x-2,y));
        }

        //left capture
        if(isOpponentPieceAt(x-1,y-1,PieceColor.WHITE)){
            if ((x-1)!=0)
                squares.add(new Cell(x-1,y-1));
            else
                handlePromotion(squares,x-1,y-1);
        }

        //righ capture
        if(isOpponentPieceAt(x-1,y+1,PieceColor.WHITE)){
            if ((x-1)!=0)
                squares.add(new Cell(x-1,y+1));
            else
                handlePromotion(squares,x-1,y+1);
        }

        //enpassantCapture
        Cell enPassantSq = board.getEnpassantSquare();
        if (enPassantSq==null)return squares;

        Cell sq = piece.getSquare();
        Cell left = new Cell(sq.getX()-1,sq.getY()-1);
        Cell right = new Cell(sq.getX()-1, sq.getY()+1);


        if (left.isEqualTo(enPassantSq) || right.isEqualTo(enPassantSq)){
            squares.add(enPassantSq);
        }
        return squares;


    }

    private ArrayList<Cell> getBlackPawnMoves(Piece piece){

        ArrayList<Cell> squares = new ArrayList<>();
        int x = piece.getSquare().getX();
        int y = piece.getSquare().getY();

        boolean oneAhead=false;
        //one move ahead
        if(isNonePieceAt(x+1,y)){
            oneAhead=true;

            if ((x+1)!=7)
                squares.add(new Cell(x+1,y));
            else
                handlePromotion(squares,x+1,y);
        }

        //two move ahead
        boolean isInSeventhRank = piece.getSquare().getX()==1 ? true :false;
        if(isNonePieceAt(x+2,y) && oneAhead && isInSeventhRank ){
            squares.add(new Cell(x+2,y));
        }

        //left capture
        if(isOpponentPieceAt(x+1,y-1,PieceColor.BLACK)){

            if ((x+1)!=7)
            squares.add(new Cell(x+1,y-1));

            else
                handlePromotion(squares,x+1,y-1);
        }

        //righ capture
        if(isOpponentPieceAt(x+1,y+1,PieceColor.BLACK)){

            if ((x+1)!=7)
                squares.add(new Cell(x+1,y+1));
            else
                handlePromotion(squares,x+1,y+1);
        }

        //enpassantCapture

        Cell enPassantSq = board.getEnpassantSquare();
        if (enPassantSq==null)return squares;

        Cell sq = piece.getSquare();
        Cell left = new Cell(sq.getX()+1,sq.getY()-1);
        Cell right = new Cell(sq.getX()+1, sq.getY()+1);

        if (left.isEqualTo(enPassantSq) || right.isEqualTo(enPassantSq)){
            squares.add(enPassantSq);
        }


        return squares;


    }



    private ArrayList<Cell> getOffsetMoves(int x,int y, PieceColor color,int xOffset,int yOffset){
        ArrayList<Cell> squares = new ArrayList<>();

        int nextX=x,nextY=y;

        while (true){
            nextX=nextX+xOffset;
            nextY=nextY+yOffset;

            if(!isValid(nextX,nextY))break;

            PieceColor currentColor = board.pieceColorAt(nextX,nextY);

            if(board.pieceColorAt(nextX,nextY)==PieceColor.NONE){
                squares.add(new Cell(nextX,nextY));
                continue;
            }

            if(currentColor == color)break;

            squares.add(new Cell(nextX,nextY));
            break;

        }

        return squares;
    }

    public ArrayList<Cell> getDiagonalMoves(Piece piece){
        int x = piece.getSquare().getX();
        int y = piece.getSquare().getY();
        PieceColor color = piece.getColor();

        ArrayList<Cell> squares = new ArrayList<>();

        int xOffset[]={-1,-1,1,1};
        int yOffset[]={-1,1,-1,1};

        for(int i=0;i<4;i++){
            squares.addAll(getOffsetMoves(x,y,color,xOffset[i],yOffset[i]));
        }
        //System.out.println(squares);
        return squares;
    }

    public ArrayList<Cell> getStraightMoves(Piece piece){
        int x = piece.getSquare().getX();
        int y = piece.getSquare().getY();
        PieceColor color = piece.getColor();

        ArrayList<Cell> squares = new ArrayList<>();

        int xOffset[]={-1,0,0,1};
        int yOffset[]={0,-1,1,0};

        for(int i=0;i<4;i++){
            squares.addAll(getOffsetMoves(x,y,color,xOffset[i],yOffset[i]));
        }
        //System.out.println(squares);
        return squares;

    }

    public ArrayList<Cell> getKnightMoves(Piece piece){
        int x = piece.getSquare().getX();
        int y = piece.getSquare().getY();
        PieceColor color = piece.getColor();

        ArrayList<Cell> squares = new ArrayList<>();
        int xOffset[]={-2,-2,-1,-1,1,1,2,2};
        int yOffset[]={-1,1,-2,2,-2,2,-1,1};

        int nextX,nextY;

        for(int i=0;i<8;i++){
            nextX=x+xOffset[i];
            nextY=y+yOffset[i];

            if(!isValid(nextX,nextY))continue;

            PieceColor currentColor = board.pieceColorAt(nextX,nextY);

            if(board.pieceColorAt(nextX,nextY)==PieceColor.NONE){
                squares.add(new Cell(nextX,nextY));
                continue;
            }

            if(currentColor == color)continue;

            squares.add(new Cell(nextX,nextY));


        }
        //System.out.println(squares);
        return squares;

    }

    private ArrayList<Cell> getKingSquares(Piece piece) {

        int x = piece.getSquare().getX();
        int y = piece.getSquare().getY();
        PieceColor color = piece.getColor();

        ArrayList<Cell> squares = new ArrayList<>();
        int xOffset[]={-1,-1,-1,0,0,1,1,1};
        int yOffset[]={-1,0,1,-1,1,-1,0,1};

        int nextX,nextY;

        for(int i=0;i<8;i++){
            nextX=x+xOffset[i];
            nextY=y+yOffset[i];

            if(!isValid(nextX,nextY))continue;

            PieceColor currentColor = board.pieceColorAt(nextX,nextY);

            if(board.pieceColorAt(nextX,nextY)==PieceColor.NONE){
                squares.add(new Cell(nextX,nextY));
                continue;
            }

            if(currentColor == color)continue;

            squares.add(new Cell(nextX,nextY));


        }

        return squares;

    }

    public ArrayList<Cell> getKingMoves(Piece piece){

        ArrayList<Cell> squares = new ArrayList<>();
        squares.addAll(getKingSquares(piece));
        //TODO : castling moves

        if (piece.getColor()==PieceColor.WHITE){
            squares.addAll(whiteCastlingMoves(piece));
        }
        else {
            squares.addAll(blackCastlingMoves(piece));
        }

        //System.out.println(squares);
        return squares;

    }

    private boolean isPieceEncountered(ArrayList<Cell> cells, PieceName name){

        //System.out.println(cells+" called for  "+name);
        if (cells==null)return false;

        for (Cell cell:cells){
            if(board.pieceNameAt(cell) == name){
                //System.out.println(name+" found at "+cell);
                return true;
            }

        }
        return false;
    }



    public boolean isUnderCheck(Piece piece){
        ArrayList<Cell> cells;


        PieceName bishop = piece.getColor() == PieceColor.WHITE ?
                PieceName.BLACKBISHOP :PieceName.WHITEBISHOP;

        PieceName queen = piece.getColor() == PieceColor.WHITE ?
                PieceName.BLACKQUEEN :PieceName.WHITEQUEEN;

        PieceName knight = piece.getColor() == PieceColor.WHITE ?
                PieceName.BLACKKNIGHT:PieceName.WHITEKNIGHT;

        PieceName rook = piece.getColor() == PieceColor.WHITE ?
                PieceName.BLACKROOK :PieceName.WHITEROOK;

        PieceName pawn = piece.getColor() == PieceColor.WHITE ?
                PieceName.BLACKPAWN :PieceName.WHITEPAWN;

        PieceName king = piece.getColor() == PieceColor.WHITE ?
                PieceName.BLACKKING :PieceName.WHITEKING;

//        boolean b= isPieceEncountered(getDiagonalMoves(piece),bishop) ;
//         boolean q1 =  isPieceEncountered(getDiagonalMoves(piece),queen);
//          boolean r =     isPieceEncountered(getStraightMoves(piece),rook) ;
//          boolean q2 =      isPieceEncountered(getStraightMoves(piece),queen) ;
//           boolean n   =  isPieceEncountered(getKnightMoves(piece),knight);
//
//           System.out.println("encouter result: "+b+" "+q1+" "+r+" "+q2+" "+n);

        ArrayList<Cell> diagonalsMoves,straightMoves,knightMoves,kingMoves,pawnMoves;
        diagonalsMoves = getDiagonalMoves(piece);
        straightMoves = getStraightMoves(piece);
        knightMoves = getKnightMoves(piece);
        kingMoves = getKingSquares(piece);
        pawnMoves = getPawnMoves(piece);


        return (isPieceEncountered(diagonalsMoves,bishop) ||
                isPieceEncountered(diagonalsMoves,queen) ||
                isPieceEncountered(straightMoves,rook) ||
                isPieceEncountered(straightMoves,queen) ||
                isPieceEncountered(knightMoves,knight)||
                isPieceEncountered(kingMoves,king) ||
                isPieceEncountered(pawnMoves,pawn));
    }


    private ArrayList<Cell> blackCastlingMoves(Piece piece) {
        ArrayList<Cell> cells = new ArrayList<>();

        if (piece.getMoveCount() > 0) return cells;

        if(isUnderCheck(piece))return cells;

        Factory factory = new Factory();

        Cell hRookSq = new Cell(0, 7);
        Cell aRookSq = new Cell(0, 0);

        //for black castling
        Piece piece1 = factory.getPiece('p');
        Piece piece2 = factory.getPiece('p');

        piece1.setSquare(new Cell(0, 5));
        piece2.setSquare(new Cell(0, 6));

        //black-right
        if (board.isSquareEmpty(0,5) && board.isSquareEmpty(0,6) &&
                board.isBlackRightCastle() &&
                board.pieceNameAt(hRookSq) == PieceName.BLACKROOK &&
                !board.hasPieceMoved(0, 7) &&
                !isUnderCheck(piece1) && !isUnderCheck(piece2)) {

            cells.add(new Cell(0, 6));
        }

        //black-left
        piece1.setSquare(new Cell(0, 2));
        piece2.setSquare(new Cell(0, 3));


        if (board.isSquareEmpty(0,1) && board.isSquareEmpty(0,2) && board.isSquareEmpty(0,3) &&
                board.isBlackLeftCastle() &&
                board.pieceNameAt(aRookSq) == PieceName.BLACKROOK &&
                !board.hasPieceMoved(0, 0) &&
                !isUnderCheck(piece1) && !isUnderCheck(piece2)) {

            cells.add(new Cell(0, 2));

        }

        return cells;
    }


    private ArrayList<Cell> whiteCastlingMoves(Piece piece){

        //System.out.println("whitecastling moves:"+board.isWhiteRightCastle()+" ,"+board.isWhiteLeftCastle());
        ArrayList<Cell> cells = new ArrayList<>();

        if (piece.getMoveCount()>0)return cells;

        if(isUnderCheck(piece))return cells;
        //whiteking right castle
        Factory factory = new Factory();
        Cell kingSq = board.getWhiteKingSquare();
        Cell hRookSq = new Cell(7,7);
        Cell aRookSq = new Cell(7,0);

        //for white castling
        Piece piece1 = factory.getPiece('P');
        Piece piece2 = factory.getPiece('P');


        piece1.setSquare(new Cell(7,5));
        piece2.setSquare(new Cell(7,6));

        //white-right


        if(board.isSquareEmpty(7,5) && board.isSquareEmpty(7,6) &&
                board.isWhiteRightCastle() &&
                board.pieceNameAt(hRookSq)==PieceName.WHITEROOK &&
                !board.hasPieceMoved(7,7) &&
                !isUnderCheck(piece1) && !isUnderCheck(piece2) ){

            cells.add(new Cell(7,6));
        }

        //white-left
       // System.out.println("now checking for left");
        piece1.setSquare(new Cell(7,2));
        piece2.setSquare(new Cell(7,3));


        if(board.isSquareEmpty(7,1) && board.isSquareEmpty(7,2) && board.isSquareEmpty(7,3) &&
                board.isWhiteLeftCastle() &&
                board.pieceNameAt(aRookSq)==PieceName.WHITEROOK &&
                !board.hasPieceMoved(7,0)&&
                !isUnderCheck(piece1) && !isUnderCheck(piece2)){

            cells.add(new Cell(7,2));
            //System.out.println(" right castle added");

        }


        return cells;

    }

    public ArrayList<Cell> getQueenMoves(Piece piece){
        int x = piece.getSquare().getX();
        int y = piece.getSquare().getY();
        PieceColor color = piece.getColor();

        ArrayList<Cell> squares = new ArrayList<>();
        squares.addAll(getStraightMoves(piece));
        squares.addAll(getDiagonalMoves(piece));

        return squares;
    }



    public static void main(String[] args) {

    }


}
