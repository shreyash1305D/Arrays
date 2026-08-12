import java.util.Arrays;

public class PrintFirst50PrimeNumber{
    public static void main(String[] args) {
        int b[] = findListOfPrime(50);
        System.out.println(Arrays.toString(b));
    }

    public static int[] findListOfPrime(int last){
    int b[] = new int[last];
    int a=0,count=0;
    while (true) {
        if(isPrime(a)){
            b[count++]=a;
        }
        if(count == last){
            break;
        }
        a++;
    }
    return b;
    }
    public static boolean isPrime(int n){
    boolean b = true;
    if( n < 2){
        b = false;
    }
    else{
        for(int i=2;i<= Math.sqrt(n);i++){
            if(n%i==0){
                b=false;
                break;
            }
        }
    }
    return b;
    }
}