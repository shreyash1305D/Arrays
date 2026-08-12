import java.util.Arrays;

public class First50PrimeInReverse {
    public static void main(String[] args) {
        int b[] = findListOfPrime(50);
        System.out.println(Arrays.toString(b));
        
    }
    public static int[] findListOfPrime(int last){
        int b[] = new int[last];
        int a=0,count=0;
        while (true) {
            if(checkPrime(a))
                //b[count++]=a;
                b[b.length-1-count++]=a;// it print in reverse formate
            if(count==last)
            break;
        a++;
        }
        return b;
    }
    public static boolean checkPrime(int n){
        boolean b=false;
        if(n<2){
            b=true;
        }
        else{
            for(int i=2;i<=Math.sqrt(n);i++){
                if(n%i==0){
                b=true;
                break;
                }
            }
        }
        return !b;
    }
}
