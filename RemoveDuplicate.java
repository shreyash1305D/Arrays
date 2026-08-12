import java.util.Arrays;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int a[] = {5,2,9,1,2,5};
        int b[] = findDuplictaes(a);
        System.out.println(Arrays.toString(b));
    }
    public static int[] findDuplictaes(int a[]){
        boolean visited[] = new boolean[a.length];
        int  b[] = new int[a.length];
        int count =0;

        for(int i=0;i<a.length;i++){
            if(visited[i]) continue;

            boolean isDuplicate = false;
            for(int j=i+1;j<a.length;j++){
                if(a[i] == a[j]){
                    visited[j] = true;
                    isDuplicate = true;
                }
            }
            if(isDuplicate){
                b[count++] = a[i];
            }
            
        }
        return Arrays.copyOf(b, count);
    }
    
}
