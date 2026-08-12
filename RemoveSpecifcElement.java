import java.util.Arrays;

public class RemoveSpecifcElement {
    public static void main(String[] args) {
        int[] arr = {10,20,30,4,80,50,60,90};
        int[] num;
        num=RemoveSpecifcElement.removeSpecifcElement(arr, 20);
        System.out.println(Arrays.toString(num));

        // System.out.println("Original Array : "+Arrays.toString(arr));
        // System.out.print("Enter the index to remove element : ");
        // Scanner sc = new Scanner(System.in);
        // int removeElement = sc.nextInt();
        // for(int i = 0 ; i< arr.length-1;i++){
        //    if(arr[i] == removeElement){
        //     for(int j=i;j<arr.length-1;j++){
        //         arr[j] = arr[j+1];
        //     }
        //    } 
        // }
        // for(int i = 0 ;i< arr.length-1;i++){
        //         num[i] = arr[i];
        // }
        // System.out.println("After removing Element : "+Arrays.toString(num));

        // sc.close();

    }
    public static int[] removeSpecifcElement(int arr[] ,  int removeElement){
        int[] num = new int[arr.length-1];
        for(int i = 0 ; i< arr.length-1;i++){
           if(arr[i] == removeElement){
            for(int j=i;j<arr.length-1;j++){
                arr[j] = arr[j+1];
            }
           } 
        }
        for(int i = 0 ;i< arr.length-1;i++){
                num[i] = arr[i];
        }
        return num;
    }
}