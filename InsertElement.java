import java.util.Arrays;

public class InsertElement{
    public static void main(String[] args){
        int[] arr ={10,20,30,40,50};
        System.out.println(Arrays.toString(InsertElement.insertSpecificElement(arr, 20,60 )));
    }
    public static int[] insertSpecificElement(int arr[], int presentElement, int Element){
        for(int i =0;i<arr.length;i++){
            if(arr[i] == presentElement){
                arr[i] = Element;
                break;
            }
        }
        return arr;
    }
}