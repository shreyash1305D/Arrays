

public class FinidNthPalindromicNumber {
    public static void main(String[] args) {
        InnerFinidNthPalindromicNumber I1 = new InnerFinidNthPalindromicNumber();
        System.out.println(I1.checkNthNumber(12));
    }
}
class InnerFinidNthPalindromicNumber {
    int checkNthNumber(int n){
        int a= 0, count =0;
        while(true){
            if(checkPalindromic(a)){
                count++;
            }
            if(count == n){
                break;
            }
            a++;
        }
        return a;
    }
    boolean checkPalindromic(int n){
        int temp =n, sum =0;
        while (temp !=0) {
            sum *=10;
            sum +=temp%10;
            temp /= 10;
        }
        return sum == n;
    }
}
