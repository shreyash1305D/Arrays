public class Swapping {
    public static void main(String[] args) {
        InnerSwapping I1 = new InnerSwapping();
        System.out.println(I1.reverseNumber(123));
    }
}
class InnerSwapping {
    int reverseNumber(int n){
        int sum=0;
        while( n !=0 ){
            sum *=10;
            sum +=n%10;
            n/=10;
        }
        return sum;
    }
}
