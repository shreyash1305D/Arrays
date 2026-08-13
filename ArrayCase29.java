import java.util.Arrays;

public class ArrayCase29 {
    public static void main(String[] args) {
        int arr[] = {15,23,18,26,72,36,49,38,60,17,22,46};
        for(int i=0;i< arr.length;i++){
            int num =arr[i];
            boolean isContain6 = false;
            while ( num > 0) {
                int last = num%10;
                if(last == 6){
                    isContain6 = true;
                    break;
                }
                num/=10;
            }
            if(arr[i] %6==0 && isContain6){
                arr[i] = -3;
            }else if (arr[i] % 6 == 0) {
                arr[i] = -1;
            }else if (isContain6) {
                arr[i]=-2;
            }

        }
        System.out.println(Arrays.toString(arr));
    }
    
}
