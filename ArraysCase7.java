import java.util.Arrays;

public class ArraysCase7{
    public static void main(String[] args) {
        int num[] ={10,20,30,40,50};

        int temp = num[0];
        for(int i=0;i<num.length-1;i++){
            num[i] = num[i+1];
        }
        num[num.length-1] = temp;
        System.out.println(Arrays.toString(num));

    }
}