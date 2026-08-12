import java.util.Arrays;

public class RemoveDuplicateElement {
    public static void main(String[] args) {
        int[] arr = { 10, 22, 10, 20, 11, 22 };
        // System.out.println(Arrays.toString(RemoveDuplicateElement.removeDuplicateElement(arr)));
        RemoveDuplicateElement.removeDuplicateElement(arr);

    }

    public static void removeDuplicateElement(int arr[]) {
        Arrays.sort(arr);
        for (int i = 0; i < arr.length - 1; i++) {
        if (arr[i] != arr[i+1]) {
        System.out.println(arr[i]+ " ");
        }
        }
        System.out.println(arr[arr.length-1]);

        // for (int i = 0; i < arr.length - 1; i++) {
        //     boolean isduplicte = false;
        //     for (int j = 0; j < i; j++) {
        //         if (arr[i] == arr[j]) {
        //             isduplicte = true;
        //             break;
        //         }
        //     }
        //     if (!isduplicte) {
        //         System.out.println(arr[i]);
        //     }
        // }

    }
}
