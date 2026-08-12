import java.util.Arrays;

public class CheckFirstandLastSame {
    public static void main(String[] args) {
        int b[] = m1(100);
        System.out.println(Arrays.toString(b));
    }
    public static int[] m1(int last){
        int b[]= new int[last];
        int a=0,count =0;
        while(true){
            if(checkNumber(a)){
                b[count++]=a;
            }
            if(count == last){
                break;
            }
            a++;
        }
        return b;
    }
    public static boolean checkNumber(int n){
        int last = n%10;
        while(n>9){
            n/=10;
        }
        return last == n;
    }
}
