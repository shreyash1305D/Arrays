import java.util.Arrays;

public class ArraysCase8 {
    public static void main(String[] args) {
        int num[] = { 10, 20, 30, 40, 50 };

        
        int temp = num[num.length - 1];
        for (int i = num.length - 1; i > 0; i--) {// 4-1\40,3-30,2-20,1-10
            num[i] = num[i - 1];
        }
        num[0] = temp;
        System.out.println(Arrays.toString(num));
    }
}
