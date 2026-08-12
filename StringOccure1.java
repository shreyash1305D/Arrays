import java.util.HashMap;
import java.util.Map;
public class StringOccure1 {
    public static void main(String[] args){
        String str = "java is fun java is important";
        String[] words = str.split(" ");

        Map<String,Integer> wordCount = new HashMap<>();

        for(String word : words){
            wordCount.put(word,wordCount.getOrDefault(word,0)+1);
        }
        System.out.println(wordCount);

    }
}
