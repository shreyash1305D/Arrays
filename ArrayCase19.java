import java.util.Arrays;

public class ArrayCase19 {
public static void main(String[] args) {
    int arr[] = {123,235,6754,3257,64,2367,288,35,645,374};
    for(int i=0;i<arr.length;i++){
        int num1=arr[i];
        int last = arr[i]%10;
        while (num1>9) {
            num1=num1/10;
        }
        arr[i] = num1*10+last;
        //System.out.print(arr[i]+" ");
        
    }
    System.out.println(Arrays.toString(arr));
}
    
}