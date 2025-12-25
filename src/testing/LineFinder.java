package testing;

import java.io.*;
import java.util.HashSet;
import java.util.Set;

public class LineFinder {

    public static void main(String[] args) throws IOException {

        String file2 = "./src/testing/depth4";
        String file1="./src/testing/depth4_std";

        System.out.println(System.getProperty("user.dir"));
        Set<String> file2Lines = new HashSet<>();
        try(BufferedReader br = new BufferedReader(new FileReader(file2))){
            String line;
            while ((line=br.readLine())!=null){
                file2Lines.add(line.trim());
            }
        }

        try(BufferedReader br = new BufferedReader(new FileReader(file1))){
            String line;
            int lineNumber = 1;
            while ((line=br.readLine())!=null){
                String trimmedLine = line.trim();

                if(!file2Lines.contains(trimmedLine)){
                    System.out.println("Not found : "+ trimmedLine+ "in "+lineNumber);
                }
                lineNumber++;
            }
        }
    }
}
