import java.util.Arrays;

public class MoveAllZeroToEnd {
    public static void main(String[] args) {
        int [] arr = {0,0,0,3,12};
        //arr=moveZero(arr); ->solution 2

        moveZero(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static int[] moveZero(int[] arr){
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] != 0){
                arr[index++] = arr[i];
            }
        }
        while (index < arr.length) {
            arr[index++] = 0; 
        }

        /* 

        ----------requried extra space------------


        int [] arr = new int[a.length];
        int j=0,k=0;
        for(int i=0;i< a.length;i++){
            if(a[i] != 0){
                arr[j] = a[i];
                j++;
            }
            else{
                arr[arr.length-1-k] = a[i];
                k++;
            }
        }
        return arr;


        */
    }
}
