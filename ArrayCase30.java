import java.util.Arrays;

public class ArrayCase30 {
    public static void main(String[] args) {
        int arr[] = {15, 23, 18, 26, 72, 36, 49, 38, 60, 17, 22, 46};
        int num[] = new int[arr.length-1];
        for(int i=0;i<arr.length-1;i++){
            int newEle;
            if(arr[i] >= arr[i+1]){
                newEle = arr[i] - arr[i+1];
            }else{
                newEle = arr[i+1] - arr[i];
            }
            num[i]=newEle;

        }
        System.out.println(Arrays.toString(num));

        
    }
}
