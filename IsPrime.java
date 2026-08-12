public class IsPrime {
    public static void main(String[] args) {
        InnerIsPrime I1 = new InnerIsPrime();
        // for(int i =1 ;i<=10;i++){
        // System.out.println(I1.checkPrime(i));
        // }
        System.out.println(I1.findNthPrime(1));

    }
}

class InnerIsPrime {
    boolean checkPrime(int n) {
        boolean b = true;
        if (n < 2) {
            b = false;
        } else {
            for (int i = 2; i <= n / 2; i++) {
                if (n % i == 0) {
                    b = false;
                    break;
                }
            }
        }
        return b;
    }
    int findNthPrime(int n){
        int a=0,count =0;
        while (true) {
            if(checkPrime(a)){
                count++;
            }
            if(count == n){
                break;
            }
            a++;
        }
        return a;
    }
}
