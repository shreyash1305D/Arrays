import java.util.Arrays;

public class ArrayCase1{
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        System.out.println("Forward: "+Arrays.toString(arr));
        System.out.print("Backward: ");
        for(int i = arr.length-1;i>=0;i--){
            
            System.out.print(arr[i]+" ");
        }
    }
}