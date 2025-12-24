package UI;

import factory.BlackPawn;
import factory.PieceName;

import java.util.Map;

public class ChessUnicode {

    private static final String fenNotation="KQRBNPkqrbnp.";
    private static final String unicode[]={
            "\u2654",
            "\u2655",
            "\u2656",
            "\u2657",
            "\u2658",
            "\u2659",
            "\u265A",
            "\u265B",
            "\u265C",
            "\u265D",
            "\u265E",
            "\u265F",
            ""
    };

    public static String getUnicode(char notation){
        int index = fenNotation.indexOf(notation);
        return unicode[index];
    }

}
