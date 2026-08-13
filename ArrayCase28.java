import java.util.Arrays;

public class ArrayCase28 {
    public static void main(String[] args) {
        int arr[] = { 10, 14, 24, 12, 18, 26, 20, 23, 22, 15, 26 };
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 4 == 0 && arr[i] % 5 == 0) {
                arr[i] = -3;
            } else if (arr[i] % 4 == 0) {
                arr[i] = -1;
            } else if (arr[i] % 5 == 0) {
                arr[i] = -2;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
