import java.util.Arrays;

public class Program1 {
    public static void main(String[] args) {
        int a[]={15,130,78,22,51,44,233,465,55,100,31};
       m1(a);
       //int b[] = m1(a);
       //System.out.println(b);
        System.out.println(Arrays.toString(a));
    }
    public static void m1(int a[]){
        //public staic int[] m2(int a[])
        for(int i=0;i<a.length;i++){
            if(i>=99){
                a[i] *=1000;
            }else if(i>=9){
                a[i] *=100;
            }else{
                a[i]*=10;
            }
            a[i]+=i+1;
        }
       // return a;
    }
}
