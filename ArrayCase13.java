import java.util.Arrays;

public class ArrayCase13 {
    public static void main(String[] args) {
        int num[] ={5, 10, 15, 20, 25};

        for(int i=0;i<num.length/2;i++){
            num[i] = num[i]+num[num.length-1-i];//30
            num[num.length-1-i] = num[i]-num[num.length-1-i];//5
            num[i] = num[i] - num[num.length-1-i];//25
        }
        System.out.println(Arrays.toString(num));
    }
}
//4,3