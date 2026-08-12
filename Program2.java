import java.util.Arrays;

public class Program2 {
    public static int[] m1(int a[]){
        for(int i=0;i<a.length;i++){
            int temp = a[i];
            if(temp%3==0){
                if(temp % 4 == 0){
                    a[i] = -3;
                }
                else{
                    a[i] = -1;
                }
            }
            else{
                if(temp %4 ==0){
                    a[i] = -2;
                }

            }
        }
        return a;
    }
    public static void main(String[] args) {
        int a[] = {13,14,18,23,24,11,22,20,15};
        int b[] = m1(a);
        System.out.println(Arrays.toString(b));
    }
    
}
