import java.util.Arrays;

public class ArraysCase16 {
    public static void main(String[] args) {
        int arr[] = {3, 6, 9, 12, 15};
        int target = 30;

        Arrays.sort(arr);

        for (int i = 0; i < arr.length - 2; i++) {
            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];

                if (sum == target) {
                    System.out.println("(" + arr[i] + ", " + arr[left] + ", " + arr[right] + ")");
                    left++;
                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
    }
}
