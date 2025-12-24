package factory;

public class Factory {
    private  final String notations = "KQRNBPkqrnbp.";
    private  PieceFactory whiteFactory,blackFactory;
    public Factory(){
        whiteFactory = new WhitePieceFactory();
        blackFactory = new BlackPieceFactory();
    }
    public  Piece getPiece(char notation){

        if(notations.indexOf(notation)==-1){
            System.out.println("Unexpected notation occurred:" + notation);
            return null;
        }

        PieceFactory pieceFactory;

        if(notation>='A' && notation<='Z')
            pieceFactory = whiteFactory;
        else
            pieceFactory = blackFactory;

        switch (notation){
            case 'P':
            case 'p':
                return pieceFactory.createPawn();

            case 'b':
            case 'B':
                return pieceFactory.createBishop();

            case 'n':
            case 'N':
                return pieceFactory.createKnight();

            case 'r':
            case 'R':
                return pieceFactory.createRook();

            case 'k':
            case 'K':
                return pieceFactory.createKing();

            case 'q':
            case 'Q':
                return pieceFactory.createQueen();

            default:
                return new NoPiece();
        }

    }


}
