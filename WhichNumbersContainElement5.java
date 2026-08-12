public class WhichNumbersContainElement5{
    public static void main(String[] args) {
        int a[] = {15,12,130,78,22,51,44,233};
        m1(a, 5);
    }
    public static void m1(int a[], int n){
        for(int  i=0;i<a.length;i++){
            int temp = a[i];
            while(temp !=0){
            if(temp % 10 == n){
                System.out.println(a[i]);
                break;
            }
            temp /=10;
        }
        }
    }
}