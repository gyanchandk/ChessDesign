package game;

import UI.Chessboard;
import com.sun.jdi.PathSearchingVirtualMachine;
import factory.*;
import mediator.*;
import randomPlay.WeightFn;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.IllegalFormatCodePointException;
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
    private boolean updateBoard = false;
    private int boardValue=0;


    public Board (String fen, MediatorInterface mediator){

        this.mediator = mediator;
        factory = new Factory();
        nullPiece = factory.getPiece('.');
        moveService = new MoveService(this);
        moveRecorder = new MoveRecorder();
        mediator.addUser(this);

        decipherFEN(fen);
    }


    private void decipherFEN(String f){
        String fen[] = f.split(" ");
        List<String> fenList = Arrays.stream(fen).toList();

        //set board with perftData.txt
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
        }
        //System.out.println(" initialised with enpassantSquare:"+enpassantSquare);


    }

    private void setEnpassantpawn(Cell tmp){
        if (turn == PieceColor.WHITE){
            enPassantPawn = pieces[tmp.getX()+1][tmp.getY()];
        }else{
            enPassantPawn = pieces[tmp.getX()-1][tmp.getY()];
        }
    }

    public boolean isSquareEmpty(int x,int y){
        if (pieces[x][y].getName() == PieceName.NULLPIECE)
            return true;

        return false;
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
        return enpassantSquare;
    }
    public PieceName pieceNameAt(Cell cell){
        return pieces[cell.getX()][cell.getY()].getName();
    }


    public void makeMove(Piece piece, Cell cell){

        decipherMove(piece,cell);

    }


    public void undoMove(){

        Memento memento = moveRecorder.getLastSavedMemento();
        if (memento==null)return;

        if (memento.isManualpromotion)
            memento = moveRecorder.getLastSavedMemento();

        for (Movement mv: memento.movements){
            placePieceAt(mv.before,mv.cell,Direction.UNDO_MOVE);

            if (mv.isCapturingCell)
                mv.before.incrementMoveCount();

        }

        enpassantSquare = memento.enPassantSq;
        //System.out.println("enpassant reset to -----------------------------------"+enpassantSquare);

        if (updateBoard)
            makeUpdateSquareMsg(memento.movements,Direction.UNDO_MOVE);
        //print();

        changeTurn();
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

                boardValue+= WeightFn.pieceValue.get(piece.getNotation());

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


        System.out.println("turn:"+turn+" enpsSQ:"+enpassantSquare+" "+clickedPiece);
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

            if (piece.getColor()!=turn){
                //System.out.println("! wrong color piece clicked");
                return;
            }

            clickedPiece = piece;

            if (piece.getColor()!=turn)return;

            updateBoard = false;
            ArrayList<Cell> moves = getMoves(piece);
            sendMessage(Event.HIGHLIGHT,moves,null);

        }

        if (event == Event.MAKE_MOVE ){
            Cell dest = squares.get(0);

            updateBoard = true;
            decipherMove(clickedPiece,dest);

        }

        if(event == Event.UNDO_MOVE){
            updateBoard = true;
            undoMove();

            System.out.println(" undo move requested in ---------------------");
        }
    }



    private void decipherMove(Piece piece,Cell dest){
        //print();
        ArrayList<Movement> movements = new ArrayList<>();
        //m1.,m2,m3
        Cell tmpEnpassant = enpassantSquare;

        enpassantSquare = null;
        Cell src = piece.getSquare();

        //System.out.println("decipher move called;"+piece.getName()+" "+src+" : "+ dest);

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
            Cell sq;
            if (piece.getName()==PieceName.WHITEPAWN){
                sq = new Cell(src.getX()-1, src.getY());
            }else {
                sq = new Cell(src.getX()+1, src.getY());
            }

            setEnpassantSquare(sq);


        }

        //enpassantmoves
        if((piece.getName()==PieceName.WHITEPAWN || piece.getName()==PieceName.BLACKPAWN) &&
                Math.abs(dest.getY()-src.getY())==1 &&
                pieceColorAt(dest.getX(),dest.getY()) == PieceColor.NONE ){

            setEnpassantpawn(tmpEnpassant);
            Cell sq = enPassantPawn.getSquare();
            movements.add(new Movement(sq,enPassantPawn,nullPiece,true));
            placePieceAt(nullPiece,sq,Direction.MAKE_MOVE);

        }

        if (dest.promoteTo!='.'){
            handlePromotionAutomatically(piece,dest,tmpEnpassant);
            return;
        }

        //manual promotion sequence
        boolean promotionMove=false;
        if ((piece.getName()== PieceName.WHITEPAWN && dest.getX()==0)
                ||(piece.getName()== PieceName.BLACKPAWN && dest.getX()==7)){

            promotionSquare = dest;
            //System.out.println("########### promotion sq is set:"+promotionSquare);
            promotionMove = true;
        }

        //normal move
        Piece destPiece = pieces[dest.getX()][dest.getY()];
        boolean isDestCapturingCell = false;
        if (destPiece.getName()!=PieceName.NULLPIECE)
        {
            isDestCapturingCell = true;
        }
        movements.add(new Movement(dest,destPiece,piece,isDestCapturingCell));
        movements.add(new Movement(src,piece,nullPiece));

        //System.out.println("src,dest"+src+" "+dest);
        placePieceAt(piece,dest,Direction.MAKE_MOVE);
        placePieceAt(nullPiece,src,Direction.MAKE_MOVE);

        if (updateBoard)
            makeUpdateSquareMsg(movements,Direction.MAKE_MOVE);


        Memento memento  = new Memento(movements,turn,tmpEnpassant);
        moveRecorder.saveMemento(memento);

        if (promotionMove){
            ArrayList<Cell> sq = new ArrayList<>();
            sq.add(dest);
            sendMessage(Event.SHOW_PROMOTION_POPUP,sq,null);
        }


        if (!promotionMove){
            changeTurn();
        }





    }
   private void setEnpassantSquare(Cell sq){
        enpassantSquare = sq;
        //System.out.println("enpassant set to +++++++++++++++++++++++++++++++"+sq);
   }

    private void handlePromotionAutomatically(Piece piece, Cell dest,Cell tmpEnpassantsq){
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

        Memento memento = new Memento(movements,turn,tmpEnpassantsq,true);
        moveRecorder.saveMemento(memento);

        changeTurn();
        if (updateBoard){
            makeUpdateSquareMsg(memento.movements,Direction.MAKE_MOVE);
        }

    }


    private void handlePromotion(char notation){

        ArrayList<Movement> movements = new ArrayList<>();
        Piece piece = factory.getPiece(notation);
        movements.add(new Movement(promotionSquare,pieceAt(promotionSquare),piece));
        placePieceAt(piece,promotionSquare,Direction.MAKE_MOVE);

        if (updateBoard)
            makeUpdateSquareMsg(movements,Direction.MAKE_MOVE);

        Memento memento  = new Memento(movements,turn,enpassantSquare,true,true);
        moveRecorder.saveMemento(memento);

        changeTurn();
    }

    public boolean isNoMoveForOpponent(){
        ArrayList<Move> moves = getAllMoves();
        int count=0;
        for (Move mv:moves){
            count+=mv.squares.size();
        }

        if (count==0)return true;

        return false;
    }

    public void checkForGameOverScenarios(){
        if (!isNoMoveForOpponent()){
            return;
        }

        if (turn==PieceColor.WHITE && moveService.isUnderCheck(pieceAt(whiteKingSquare)))
            sendMessage(Event.GAME_OVER,null,"BLACK WON BY CHECKMATE !");

        else if (turn==PieceColor.BLACK && moveService.isUnderCheck(pieceAt(blackKingSquare)))
            sendMessage(Event.GAME_OVER,null,"WHITE WON BY CHECKMATE !");

        else
            sendMessage(Event.GAME_OVER,null, "S T A L E M A T E");
    }


    private void changeTurn(){
        if (turn == PieceColor.BLACK){
            turn = PieceColor.WHITE;

            if (updateBoard){
                checkForGameOverScenarios();
                sendMessage(Event.CLOCK_TICKING_FOR_WHITE,null,null);
            }

        }
        else{
            turn = PieceColor.BLACK;

            if (updateBoard){
                checkForGameOverScenarios();
                sendMessage(Event.CLOCK_TICKING_FOR_BLACK,null,null);
            }

        }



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
//            System.out.println("before making move:"+piece.getSquare()+" >> "+move);
//            print();
//            moveRecorder.showRecord();
//            System.out.println("=========end===========");
            updateBoard = false;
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

    public String displayBoard(){


        StringBuilder sb = new StringBuilder();
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){

                sb.append(pieces[i][j].getNotation());
            }

        }

        return sb.toString();
    }
}
