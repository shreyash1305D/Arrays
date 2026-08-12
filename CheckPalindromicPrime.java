public class CheckPalindromicPrime {
   public static void main(String[] args) {
    InnerCheckPalindromicPrime I1 = new InnerCheckPalindromicPrime();
    System.out.println(I1.checkBoth(121));
   }
}

class InnerCheckPalindromicPrime {
    boolean b = true;

    boolean checkPrime(int n) {

        if (n < 2) {
            b = false;
        } else {
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    b = false;
                    break;
                }
            }

        }
        return b;
    }

    boolean checkPalindromicPrime(int n) {
        int temp = n, sum = 0;
        while (temp != 0) {
            sum *= 10;
            sum += temp % 10;
            temp /= 10;
        }
        return sum == n;
    }
    boolean checkBoth(int n){
        return checkPrime(n) &&  checkPalindromicPrime(n);
    }

}
