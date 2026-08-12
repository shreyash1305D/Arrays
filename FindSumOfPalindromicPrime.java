public class FindSumOfPalindromicPrime {
    public static void main(String[] args) {
        InnerFindSumOfPalindromicPrime I1 = new InnerFindSumOfPalindromicPrime();
        System.out.println(I1.findNthPalindromPrime(4));
    }
}

class InnerFindSumOfPalindromicPrime {

    boolean checkPrime(int n) {
        boolean b = true;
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

    boolean checkPalindrom(int n) {
        int sum = 0, temp = n;
        while (temp != 0) {
            sum *= 10;
            sum += temp % 10;
            temp /= 10;
        }
        return sum == n;
    }

    boolean checkPalindromAndPrime(int n) {
        return checkPalindrom(n) && checkPrime(n);
    }

    int findNthPalindromPrime(int n) {
        int a = 0, count = 0,sum =0;
        while (true) {
            if (checkPalindromAndPrime(a)) {
                sum +=a;
                count++;
            }
            if (count == n) {
                break;
            }
            a++;
        }
        return sum;
    }
}
