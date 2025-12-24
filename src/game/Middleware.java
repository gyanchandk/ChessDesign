package game;

public class Middleware {

    public static String expandFEN(String fen){

        StringBuilder sb = new StringBuilder();
        for(char ch : fen.toCharArray()){
            if(ch=='/')continue;

            if(ch>='1' && ch<='8'){
                int count = ch-'0';
                for(int i=0;i<count;i++)sb.append('.');
                continue;
            }

            sb.append(ch);
        }
        return sb.toString();
    }

    public static Cell squareNotationToCell(String str){
        int x = 8-(str.charAt(1)-'0');
        int y = str.charAt(0)-'a';

        return new Cell(x,y);
    }

    public static void main(String[] args) {
        //System.out.println(expandFEN("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR"));

    }
}
