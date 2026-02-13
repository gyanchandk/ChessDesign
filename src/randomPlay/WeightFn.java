package randomPlay;

import java.util.HashMap;
import java.util.Map;

public class WeightFn {

    public static Map<Character,Integer> pieceValue = new HashMap<>(){{
        put('p',-10);
        put('b',-30);
        put('n',-30);
        put('r',-50);
        put('q',-90);
        put('k',-100);

        put('P',10);
        put('B',30);
        put('N',30);
        put('R',50);
        put('Q',90);
        put('K',100);

        put('.',0);

    }};

    public static void main(String[] args) {
        System.out.println(pieceValue.get('k'));

    }

}
