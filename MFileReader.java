import java.io.BufferedReader;
import java.io.*;

public class MFileReader {
    public static void main(String[] args) {
        String fileName = "temp.txt";
        try(BufferedReader br = new BufferedReader(new FileReader(fileName))){
            
            String line;
            while((line = br.readLine())!=null){
                System.out.println(line);
            }

        }catch(FileNotFoundException e){
            System.out.println(e);
        }catch(IOException e){
            System.out.println(e);
        }
    }
}
