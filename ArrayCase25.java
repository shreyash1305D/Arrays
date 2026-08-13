import java.util.Arrays;

public class ArrayCase25 {
    public static void main(String[] args) {
        int arr[] = {123,235,6754,3257,64,2367,288,35,645,374,56};
        for(int i=0;i<arr.length;i++){
            int num = arr[i],sum =0;
            while (num > 0) {
                sum =  sum *10+num%10;
                
                num/=10;
                
            }
            arr[i] = sum;
        }
        System.out.println(Arrays.toString(arr));
    }
}
