public class PerfectNumber {
    public static void main(String[] args) {
        InnerPerfectNumber I1 = new InnerPerfectNumber();
        System.out.println(I1.perfectNumber(28));
    }
}
class InnerPerfectNumber {
    boolean perfectNumber(int n){
        int temp=n,sum =0;
        for(int i=1;i<=temp/2;i++){
            if(temp % i == 0){
                sum +=i;
            }
        }
        return sum == n;
    }
    
}
