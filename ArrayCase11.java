import java.util.Arrays;

public class ArrayCase11 {
    public static void main(String[] args) {
        int num[] ={1, 2, 3, 4, 5};

        for(int i=0;i<num.length-1;i++){
            num[i] = num[i]+num[i+1];
            num[i+1] = num[i]-num[i+1];
            num[i] = num[i]-num[i+1];
        }
        System.out.println(Arrays.toString(num));

        num = new int[]{1,2,3,4,5};
        
        for(int i= num.length-1;i>0;i--){
            num[i] = num[i]+num[i-1];//5+4=9
            num[i-1]= num[i]-num[i-1];//9-4=5
            num[i] = num[i] - num[i-1];//9-5=4
        }
        System.out.println(Arrays.toString(num));
    }
}
