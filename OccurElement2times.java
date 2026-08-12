import java.util.HashMap;
import java.util.Map;

public class OccurElement2times {
    public static void main(String[] args) {
        int[] arr ={1,2,1,45,68,2,45,6,5,3,7};
        Map<Integer,Integer> mp = new HashMap<>();
        for(int n : arr){
            mp.put(n,mp.getOrDefault(n, 0)+1);
        }
        System.out.println(mp);
        for(Map.Entry<Integer,Integer> e : mp.entrySet()){
            if(e.getValue() > 1){
                System.out.println(e.getKey() + ":"+ e.getValue());
            }
        }
    }
}
