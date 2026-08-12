import java.util.Arrays;

public class ArraysCase20 {
    public static void main(String[] args) {
        int arr[] = {123,235,6754,3257,64,2367,288,35,645,374};
        
        for(int i=0;i<arr.length;i++){
            int num = arr[i];
            int count=1;
            while(num > 9){
                num/=10;
                count*=10;
            }
            int first = arr[i]%count;
            arr[i] = first*10+num;

        }
        System.out.println(Arrays.toString(arr));
    }
}
