import java.util.Arrays;

public class ArraysCase21 {
    public static void main(String[] args) {
        int arr[] = {123,235,6754,3257,64,2367,288,35,645,374};
        
        for(int i=0;i<arr.length;i++){
            int num = arr[i];
            int last = num % 10;   // last digit
            int remaining = num / 10; // rest of digits
            
            // Step 1: Find multiplier (to place last digit at front)
            int multiplier = 1;
            int temp = remaining;
            while(temp > 0){
                multiplier *= 10;
                temp /= 10;
            }
            
            // Step 2: Construct new number
            arr[i] = last * multiplier + remaining;
        }
        
        System.out.println(Arrays.toString(arr));
    }
}
