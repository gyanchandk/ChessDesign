package game;

import UI.Chessboard;
import com.sun.jdi.PathSearchingVirtualMachine;
import factory.*;
import mediator.*;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Board  implements User {
    private MediatorInterface mediator;
    private Piece pieces[][] = new Piece[8][8];
    private Factory factory;
    private  MoveService moveService;
    private int z=0;
    private Piece clickedPiece ;
    private MoveRecorder moveRecorder;
    private Cell whiteKingSquare,blackKingSquare;
    private Cell enpassantSquare;
    private Piece enPassantPawn;
    private Piece nullPiece;
    private PieceColor turn;
    private boolean whiteRightCastle,whiteLeftCastle,blackRightCastle,blackLeftCastle;
    private boolean promotionFlag =false;
    private Cell promotionSquare;
    private long captureCount;
    private ArrayList<Cell> rmoves;


    public Board (Game game,String fen, MediatorInterface mediator){

        this.mediator = mediator;
        factory = new Factory();
        nullPiece = factory.getPiece('.');
        moveService = new MoveService(this);
        mediator.addUser(this);

        decipherFEN(fen);
    }

    private void decipherFEN(String f){
        String fen[] = f.split(" ");
        List<String> fenList = Arrays.stream(fen).toList();

        //set board with fen
        String fenBoard  = fenList.get(0);
        setBoardWithFEN(fenBoard);
        sendMessage(Event.UPDATE_WITH_FEN,null,fenBoard);

        //set castling rights
        initialCastlingRigts(fenList.get(2));

        //set turn
        //System.out.println(f+" // "+fenList.get(1));
        if(fenList.get(1).equals("w")){
            turn = PieceColor.WHITE;
        }else {
            turn = PieceColor.BLACK;
        }

        //System.out.println(" game starts with:"+turn);

        //set-enpassantsq
        String enStr = fenList.get(3);
        if (!enStr.equals("-")){
            enpassantSquare = Middleware.squareNotationToCell(enStr);
            setEnpassantpawn();
        }
        //System.out.println(" initialised with enpassantSquare:"+enpassantSquare);


    }

    private void setEnpassantpawn(){
        if (turn == PieceColor.WHITE){
            enPassantPawn = pieces[enpassantSquare.getX()+1][enpassantSquare.getY()];
        }else{
            enPassantPawn = pieces[enpassantSquare.getX()-1][enpassantSquare.getY()];
        }
    }

    public boolean isSquareEmpty(int x,int y){
        if (pieces[x][y].getName() == PieceName.NULLPIECE)
            return true;

        return false;
    }
    public void addMoveRecorder(MoveRecorder recorder){
        this.moveRecorder = recorder;
    }

    private void initialCastlingRigts(String str){

        if(str.indexOf('K')!=-1){
            whiteRightCastle= true;
        }
        if(str.indexOf('Q')!=-1){
            whiteLeftCastle= true;
        }
        if(str.indexOf('k')!=-1){
            blackRightCastle= true;
        }

        if(str.indexOf('q')!=-1){
            blackLeftCastle= true;
        }
    }

    public boolean isWhiteLeftCastle() {
        return whiteLeftCastle;
    }

    public boolean isWhiteRightCastle() {
        return whiteRightCastle;
    }

    public boolean isBlackLeftCastle() {
        return blackLeftCastle;
    }

    public boolean isBlackRightCastle() {
        return blackRightCastle;
    }

    public Cell getEnpassantSquare() {
        if (enpassantSquare!=null)return enpassantSquare;
        return moveRecorder.getEnpassantSqFromRecord();
    }
    public PieceName pieceNameAt(Cell cell){
        return pieces[cell.getX()][cell.getY()].getName();
    }


    public void makeMove(Piece piece, Cell cell){

        clickedPiece = piece;
        decipherMove(piece,cell);

    }


    public void undoMove(){

        Memento memento = moveRecorder.getLastSavedMemento();
        if (memento==null)return;

        //TODO: uncomment when promotion requires intervention
//        if (memento.isPromotionMove)
//            memento = moveRecorder.getLastSavedMemento();

        for (Movement mv: memento.movements){
            placePieceAt(mv.before,mv.cell,Direction.UNDO_MOVE);

            if (mv.isCapturingCell)
                mv.before.incrementMoveCount();

        }

        enpassantSquare = memento.enPassantSq;
        changeTurn();

        makeUpdateSquareMsg(memento.movements,Direction.UNDO_MOVE);
        //print();

    }

    private  void placePieceAt(Piece piece, Cell cell,Direction direction){
        pieces[cell.getX()][cell.getY()]=piece;
        piece.setSquare(cell);

        if (direction==Direction.MAKE_MOVE)
                piece.incrementMoveCount();
        else if(direction==Direction.UNDO_MOVE){
            piece.decrementMoveCount();
        }

        if (piece.getName() == PieceName.WHITEKING){
            whiteKingSquare = cell;
        }else if(piece.getName()==PieceName.BLACKKING){
            blackKingSquare = cell;
        }
    }


    private void setBoardWithFEN(String fen){
        String expandedFEN = Middleware.expandFEN(fen);

        //System.out.println(expandedFEN);
        int index=0;
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                Piece piece = factory.getPiece(expandedFEN.charAt(index++));

                piece.setSquare(new Cell(i,j));
                pieces[i][j]=piece;

                if (piece.getName()==PieceName.WHITEKING){
                    whiteKingSquare = piece.getSquare();
                } else if (piece.getName()==PieceName.BLACKKING) {
                    blackKingSquare = piece.getSquare();
                }

            }
        }


    }

    public Cell getBlackKingSquare() {
        return blackKingSquare;
    }

    public Cell getWhiteKingSquare() {
        return whiteKingSquare;
    }

    public void print(){
        System.out.println();
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                System.out.print(pieces[i][j].getNotation()+" ");
            }
            System.out.println();
        }

        System.out.println("turn:"+turn+" enpsSQ:"+enpassantSquare+" enPawn:"+enPassantPawn);
    }

    PieceColor pieceColorAt(int i,int j){
        return pieces[i][j].getColor();
    }

    public boolean hasPieceMoved(int x,int y){
        return (pieces[x][y].getMoveCount()==0 ?false :true);
    }

    public Piece pieceAt(Cell cell){
        return pieces[cell.getX()][cell.getY()];
    }


    @Override
    public void sendMessage(Event event, ArrayList<Cell> squares, String msg) {
        mediator.sendMessage(this,event,squares,msg);
    }

    @Override
    public void recieveMessage(Event event, ArrayList<Cell> squares, String msg) {
        if (event == Event.QUEEN_PROMOTION ||
                event==Event.KNIGHT_PROMOTION ||
                event==Event.ROOK_PROMOTION ||
                event==Event.BISHOP_PROMOTION){

            handlePromotion(msg.charAt(0));
        }
        if(event == Event.SQUARE_CLICKED ){


            Cell cell = squares.get(0);
            Piece piece = pieces[cell.getX()][cell.getY()];
            clickedPiece = piece;
            //System.out.println("board :receivemsg:"+event +" "+piece.getName());

            if (piece.getColor()!=turn)return;


            ArrayList<Cell> moves = getMoves(piece);
            //System.out.println(piece.getName()+" "+cell+ " >> " + moves);

            sendMessage(Event.HIGHLIGHT,moves,null);

        }

        if (event == Event.MAKE_MOVE ){
            Cell dest = squares.get(0);
            makeMove(clickedPiece,dest);

        }

        if(event == Event.UNDO_MOVE){
            undoMove();
        }
    }



    private void decipherMove(Piece piece,Cell dest){
        //print();
        ArrayList<Movement> movements = new ArrayList<>();
        //m1.,m2,m3

        Cell src = piece.getSquare();

        //System.out.println(piece.getName()+" "+src+" : "+ dest);

        //castling moves
        if (piece.getName() == PieceName.WHITEKING &&
                Math.abs(dest.getY() -src.getY())==2){

            if (dest.getY()>src.getY()){
                //right-castle
                Piece hRook = pieces[7][7];
                placePieceAt(hRook,new Cell(7,5),Direction.MAKE_MOVE);
                placePieceAt(nullPiece,new Cell(7,7),Direction.MAKE_MOVE);

                movements.add(new Movement(new Cell(7,5),nullPiece,hRook));
                movements.add(new Movement(new Cell(7,7),hRook,nullPiece));


            }
            else {
                Piece aRook = pieces[7][0];
                placePieceAt(aRook,new Cell(7,3),Direction.MAKE_MOVE);
                placePieceAt(nullPiece,new Cell(7,0),Direction.MAKE_MOVE);

                movements.add(new Movement(new Cell(7,3),nullPiece,aRook));
                movements.add(new Movement(new Cell(7,0),aRook,nullPiece));
            }

        }
        if (piece.getName()==PieceName.BLACKKING &&
                Math.abs(dest.getY() -src.getY())==2){

            if (dest.getY()>src.getY()){
                //right-castle
                Piece hRook = pieces[0][7];
                placePieceAt(hRook,new Cell(0,5),Direction.MAKE_MOVE);
                placePieceAt(nullPiece,new Cell(0,7),Direction.MAKE_MOVE);

                movements.add(new Movement(new Cell(0,5),nullPiece,hRook));
                movements.add(new Movement(new Cell(0,7),hRook,nullPiece));

            }
            else{
                //left-castle
                Piece aRook = pieces[0][0];
                placePieceAt(aRook,new Cell(0,3),Direction.MAKE_MOVE);
                placePieceAt(nullPiece,new Cell(0,0),Direction.MAKE_MOVE);

                movements.add(new Movement(new Cell(0,3),nullPiece,aRook));
                movements.add(new Movement(new Cell(0,0),aRook,nullPiece));
            }

        }
        //twosquare -ahead move by pawn

        if((piece.getName()==PieceName.WHITEPAWN || piece.getName()==PieceName.BLACKPAWN) &&
                Math.abs(dest.getX()-src.getX())==2){
            //System.out.println(" time to set enpassant sq:"+src);

            if (piece.getName()==PieceName.WHITEPAWN){
                enpassantSquare = new Cell(src.getX()-1, src.getY());
            }else {
                enpassantSquare = new Cell(src.getX()+1, src.getY());
            }


        }

        //enpassantmoves
        if((piece.getName()==PieceName.WHITEPAWN || piece.getName()==PieceName.BLACKPAWN) &&
                Math.abs(dest.getY()-src.getY())==1 &&
                pieceColorAt(dest.getX(),dest.getY()) == PieceColor.NONE ){

//            System.out.println("how ?"+piece.getName()+" "+src+" "+dest);
//            print();
            Cell enpSq;
            enpSq= moveRecorder.getEnpassantSqFromRecord();

//            if (enpassantSquare==null)
//                enpSq= moveRecorder.getEnpassantSqFromRecord();
//            else enpSq = enpassantSquare;
//
            if (enpSq==null){
                moveRecorder.showRecord();
                System.out.println("----------------------how ?"+piece.getName()+" "+src+" "+dest );
                print();

            }

            setEnPassantPawn(enpSq);
            Cell sq = enPassantPawn.getSquare();
            movements.add(new Movement(sq,enPassantPawn,nullPiece,true));
            placePieceAt(nullPiece,sq,Direction.MAKE_MOVE);

        }

        if (dest.promoteTo!='.'){
            handlePromotionAutomatically(piece,dest);
            return;
        }


        //promotion moves
//        if (piece.getName()==PieceName.WHITEPAWN && dest.getX()==0){
//            promotionFlag = true;
//            promotionSquare = dest;
//        }
//
//        if (piece.getName()==PieceName.BLACKPAWN && dest.getX()==7){
//            promotionFlag = true;
//            promotionSquare = dest;
//        }

        //normal move
        Piece destPiece = pieces[dest.getX()][dest.getY()];
        boolean isDestCapturingCell = false;
        if (destPiece.getName()!=PieceName.NULLPIECE)
        {
            isDestCapturingCell = true;
        }
        movements.add(new Movement(dest,destPiece,piece,isDestCapturingCell));
        movements.add(new Movement(src,piece,nullPiece));
        placePieceAt(piece,dest,Direction.MAKE_MOVE);
        placePieceAt(nullPiece,src,Direction.MAKE_MOVE);
        makeUpdateSquareMsg(movements,Direction.MAKE_MOVE);


        Memento memento  = new Memento(movements,turn,enpassantSquare);
        if (enpassantSquare!=null){
            System.out.println(" ##############memento:"+memento);
        }
        moveRecorder.saveMemento(memento);
        enpassantSquare = null;

        changeTurn();


       // print();

    }

    private void setEnPassantPawn(Cell tmp){

        if (tmp==null){
            print();
            moveRecorder.showRecord();
            System.out.println(rmoves);
        }
        Cell sq;
        if (turn == PieceColor.WHITE){
            sq = new Cell(tmp.getX()+1, tmp.getY());

        }else {
            sq = new Cell(tmp.getX()-1, tmp.getY());
        }
        enPassantPawn = pieceAt(sq);
    }
    private void handlePromotionAutomatically(Piece piece, Cell dest){
        Cell src = piece.getSquare();
        Piece destPiece = pieceAt(dest);

        boolean isDestCapturingCell = false;
        if (destPiece.getName()!=PieceName.NULLPIECE)
        {
            isDestCapturingCell = true;
        }

        placePieceAt(nullPiece,src,Direction.MAKE_MOVE);
        Piece promotedPiece = factory.getPiece(dest.promoteTo);
        placePieceAt(promotedPiece,dest,Direction.MAKE_MOVE);

        piece.incrementMoveCount();
        promotedPiece.setMoveCount(piece.getMoveCount());


        ArrayList<Movement> movements = new ArrayList<>();
        movements.add(new Movement(src,piece,nullPiece));
        movements.add(new Movement(dest,destPiece,promotedPiece,isDestCapturingCell));

        Memento memento = new Memento(movements,turn,enpassantSquare,true);
        moveRecorder.saveMemento(memento);

        makeUpdateSquareMsg(memento.movements,Direction.MAKE_MOVE);
        changeTurn();

    }

    private void initiatePromotionMsg(Cell dest){
        promotionSquare = dest;
        Event event;

        if (turn == PieceColor.WHITE)
            event = Event.SHOW_WHITE_PROMOTION_PANEL;
        else
            event = Event.SHOW_WHITE_PROMOTION_PANEL;

        sendMessage(event,null,null);

    }


    private void handlePromotion(char notation){
        ArrayList<Movement> movements = new ArrayList<>();
        Piece piece = factory.getPiece(notation);
        movements.add(new Movement(promotionSquare,pieceAt(promotionSquare),piece));
        placePieceAt(piece,promotionSquare,Direction.MAKE_MOVE);

        makeUpdateSquareMsg(movements,Direction.MAKE_MOVE);

        Memento memento  = new Memento(movements,turn,enpassantSquare,true);
        moveRecorder.saveMemento(memento);
        promotionFlag = false;
    }

    private void changeTurn(){
        if (turn == PieceColor.BLACK)
            turn = PieceColor.WHITE;
        else
            turn = PieceColor.BLACK;
    }

    private void makeUpdateSquareMsg(ArrayList<Movement> movements, Direction direction){
        ArrayList<Cell> updatedSquares = new ArrayList<>();
        String msg ="";

        for (Movement mv: movements){
            updatedSquares.add(mv.cell);
            if (direction == Direction.MAKE_MOVE)
                msg+=mv.after.getNotation();
            else
                msg+=mv.before.getNotation();
        }

        sendMessage(Event.UPDATE_SQUARES,updatedSquares,msg);
    }

    public void setClickedPiece(Piece piece){
        clickedPiece = piece;
    }

    public ArrayList<Cell> getMoves(Piece piece){
        //System.out.println(" active enpassant square : "+ enpassantSquare);
        ArrayList<Cell> moves = generateAllMoves(piece);

        //System.out.println("before refinement");
        //print();
        ArrayList<Cell> refinedMoves = new ArrayList<>();

        if (moves ==null)return null;

        Piece king ;

        if (piece.getColor() == PieceColor.WHITE){
            king = pieceAt(whiteKingSquare);
        }else{
            king = pieceAt(blackKingSquare);
        }

        for (Cell move: moves){
            System.out.println("before making move:"+piece.getSquare()+" >> "+move);
            print();
            moveRecorder.showRecord();
            System.out.println("=========end===========");
            makeMove(piece,move);
            //System.out.println("after making move:"+move);
            //print();
            if(!moveService.isUnderCheck(king))
                refinedMoves.add(move);

            //System.out.println("before undo move:"+move);
            //print();

            undoMove();
            //System.out.println("after undo move:"+move);
            //print();


        }
        //System.out.println(refinedMoves.size()+">>refined moves:"+refinedMoves);
        rmoves = refinedMoves;
        return refinedMoves;
    }

    private ArrayList<Cell> generateAllMoves(Piece piece){

        switch (piece.getName()){
            case WHITEPAWN:
            case BLACKPAWN:
                return moveService.getPawnMoves(piece);

            case WHITEBISHOP:
            case BLACKBISHOP:
                return moveService.getDiagonalMoves(piece);

            case WHITEKNIGHT:
            case BLACKKNIGHT:
                return moveService.getKnightMoves(piece);

            case WHITEROOK:
            case BLACKROOK:
                return moveService.getStraightMoves(piece);

            case WHITEKING:
            case BLACKKING:
                return moveService.getKingMoves(piece);

            case WHITEQUEEN:
            case BLACKQUEEN:
                return moveService.getQueenMoves(piece);

            default:
                return null;
        }
    }

    public ArrayList<Move> getAllMoves(){
        ArrayList<Move> moves = new ArrayList<>();
        for (int i=0;i<8;i++){
            for (int j=0;j<8;j++){

                if (pieces[i][j].getColor() == turn){
                    //System.out.println(i+" ,"+j+ ">>"+enpassantSquare+" "+enPassantPawn);
                    moves.add(new Move(pieces[i][j],getMoves(pieces[i][j])));
                }
            }
        }

        //System.out.println(moves);
        return moves;

    }


    public ArrayList<Move> getMovesForPieceAt(Cell cell){
        ArrayList<Move> moves = new ArrayList<>();
        moves.add(new Move(pieceAt(cell),getMoves(pieceAt(cell))));
        return moves;
    }
}
