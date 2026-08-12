public class FibonacciSeries {
    public static void main(String args[]){
        int n=7,first=0,second=1;
        for(int i=1;i<=n;i++){
            System.out.print(first +" ");
            int next = first+second;
            first = second;
            second = next;
        }
    }
}
/*
 
-------------method 2--------------------
class Main {
    public static void main(String[] args) {
            int n=10;
            for(int i=1;i<=n ;i++){
                System.out.print(fibo(i)+" ");
            }
        
    }
    public static int fibo(int n){
        if( n<= 1) 
            return n;
        return fibo(n-1)+ fibo(n-2);
    }
}

 */
