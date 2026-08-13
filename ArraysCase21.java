import java.util.Arrays;

public class ArraysCase21 {
    public static void main(String[] args) {
        int arr[] = {123,235,6754,3257,64,2367,288,35,645,374};
        
        for(int i=0;i<arr.length;i++){
            int num = arr[i];
            int last = num % 10;
            int remaining = num / 10;
        
             int count = 1;
             while(num > 9){
                 count *= 10;
                 num /= 10;
             }

             arr[i] = last * count + remaining;
         }
        
        System.out.println(Arrays.toString(arr));
    }
}
