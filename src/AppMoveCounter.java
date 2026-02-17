

import testing.Perft;

public class AppMoveCounter {

    public static void main(String[] args) {

        String fen = "r3k2r/p1ppqpb1/bn2pnp1/3PN3/1p2P3/2N2Q1p/PPPBBPPP/R3K2R w KQkq - 0 1"; //wikipete


        Perft perft = new Perft();
        perft.generateResult(3,fen);





    }
}