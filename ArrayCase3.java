import java.util.Arrays;

public class ArrayCase3 {
    public static void main(String[] args) {
        int [] arr= {2,4,6,8,10};
        // float sum=0;
        // for(int num : arr){
        //     sum += num;
        // }
        // sum /=arr.length;
        double avg  = Arrays.stream(arr).average().orElse(0.0);
        System.out.println("Average = "+avg);
    }
}
