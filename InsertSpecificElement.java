import java.util.Arrays;

public class InsertSpecificElement {
    public static void main(String[] args) {
        int[] arr = {25, 14, 56, 15, 36, 56, 77, 18, 29, 49};
        System.out.println(Arrays.toString(InsertSpecificElement.insertSpecificElement(arr, 24, 14m  )));
    }
    public static int[] insertSpecificElement(int arr[] , int num, int index) {
        for(int i=0;i<arr.length;i++){
            if(arr[i]==index){
                arr[i] = num;
            }
        }
        return arr;
    }
}


