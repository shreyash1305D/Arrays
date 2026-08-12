import java.util.Arrays;

public class ReverseArr {
    public static void main(String[] args) {
        int a[]={10,20,30,40,50};
        for(int i=0;i<a.length/2;i++){
                int temp = a[i];        // temp = 10;
                a[i]= a[a.length-1-i];  // a[0] = a[5-1-0]->a[4]=50;
                a[a.length-1-i] = temp; // a[5-1-0]->a[4] = 10;  array= [50,20,30,40,10] for iteration -> 1
        }
        System.out.println(Arrays.toString(a));
       }
}
