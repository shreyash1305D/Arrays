import java.util.Arrays;

public class First50Palindrome {
    public static void main(String[] args) {
        int b[] = m1(50);
        System.out.println(Arrays.toString(b));
    }
    public static int[] m1(int last){
        int count=0,a=0;
        int b[]=new int[last];
        while (true) {
            if(checkPalindrome(a))
                b[count++]=a;
            if(count==last)
                break;
            a++;
        }
        return b;
    }
    public static boolean checkPalindrome(int n){
        int temp=n,sum=0;
        while (temp !=0) {
            sum *=10;
            sum+=temp%10;
            temp/=10;
        }
        return sum == n;
    }
}
