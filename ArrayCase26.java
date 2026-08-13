import java.util.Arrays;

public class ArrayCase26 {
    public static void main(String[] args) {
        int arr[] = {123,235,6754,3257,64,2367,288,35,645,374,56};
        for(int i =0;i<arr.length;i++){
            int num=arr[i];
            
            int last2 =0;
            while (num > 0) {
                int last1 = num%10;
                if(last2 <= last1)
                    last2=last1;
            
                num/=10;
            }
            arr[i] = last2;
        }
        System.out.println(Arrays.toString(arr));
    }
}
