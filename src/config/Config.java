package config;

public class Config {

    public static String getDefaultFen(){
        String fen = "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1";

       //fen = "r3k2r/p1ppqpb1/bn2pnp1/3PN3/1p2P3/2N2Q1p/PPPBBPPP/R3K2R w KQkq - 0 1"; //wikipete

        //fen = "7k/3P4/8/8/8/8/3p4/K7 w - - 0 1";  //ch
        //fen ="k7/7R/P7/8/8/8/8/K7 w - - 0 1"; //sta

        return fen;
    }
}
