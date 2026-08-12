public class CheckPrimeAndTwist {
    public static void main(String[] args) {
        InnerCheckPalindromicPrime I1  = new InnerCheckPalindromicPrime();
        System.out.println(I1.checkPalindromicPrime(13));
    }
}
class InnerCheckPrimeAndTwist {
    boolean checkPrime(int n){
        boolean b= true;
        if( n < 2){
            b = false;
        }
        else{
            for(int i = 2; i<= Math.sqrt(n);i++){
                if(n%i==0){
                    b= false;
                    break;
                }
            }
        }
        return b;
    }
    int  checkTwist(int n){
        int sum =0;
        while(n !=0){
            sum *=10;
            sum += n%10;
            n/=10;
        }
        return sum;
    }
    boolean checkPrimeAndTwist(int n){
        return checkPrime(n) && checkPrime(checkTwist(n));
    }
    
}
