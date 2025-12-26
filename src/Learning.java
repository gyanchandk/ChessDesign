import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Learning {
    static ArrayList<PerftResult> data = new ArrayList<>();
    static class PerftResult{
        int depth;
        int nodes;
        String fen;

        PerftResult(int d,int n,String f){
            depth = d;
            nodes = n;
            fen = f;

        }

        @Override
        public String toString() {
            return "d:"+depth+",n:"+nodes+",fen:"+fen;
        }
    }

    public static String preProcess(String str, int start){
        //System.out.println("preprocess:"+str);
        String list[]= str.split(":");
        String fen = list[1];

        return fen.substring(start,fen.length()-1);
    }
    public static void main(String[] args) throws IOException {

        FileReader file = new FileReader("./src/testing/perftData.txt");
        Scanner scanner = new Scanner(file);

        int depth=0,nodes=0;
        String fen="";
        while (scanner.hasNextLine()){
            String str = scanner.nextLine();
            if (str.contains("{")){
                continue;
            }

            if (str.contains("}")){
                data.add(new PerftResult(depth,nodes,fen));
                continue;
            }

            if(str.contains("depth")){
                str = preProcess(str,0);
                depth = Integer.parseInt(str);
            }
            else if (str.contains("nodes")){
                str = preProcess(str,0);
                nodes = Integer.parseInt(str);
            } else if (str.contains("fen")) {
                str = preProcess(str,1);
               fen = str;
            }
        }

        System.out.println(data);


    }
}
