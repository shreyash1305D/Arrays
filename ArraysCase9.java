import java.util.Arrays;

public class ArraysCase9 {
    public static void main(String[] args) {
        int num[] = {10,20,30,40,50};

        num[0] +=num[num.length-1];

        num[num.length-1] = num[0] - num[num.length-1];
        num[0] -=num[num.length-1];

        System.out.println(Arrays.toString(num));
    }
}
