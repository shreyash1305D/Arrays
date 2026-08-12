import java.util.Arrays;

public class ShiftFirstEleToLastIndex {
    public static void main(String[] args) {
        int a[] ={10,20,30,40,50};
        int temp = a[0];
        for(int i=1;i<a.length;i++){
            a[i-1]=a[i];
        }
        a[a.length-1]=temp;//a[5-1]=10
        System.out.println(Arrays.toString(a));
    }
}
