import java.util.HashMap;
import java.util.Map;

public class CharectorCount {
   public static void main(String[] args) {
    String str = "programming";
    Map<Character, Integer> charCount = new HashMap<>();
    for(char c :str.toCharArray()){
        charCount.put(c,charCount.getOrDefault(c,0)+1); 
    }
    System.out.println(charCount);
   } 
}
