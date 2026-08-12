public class ArrayCase6 {
    public static void main(String[] args) {
        int [] arr = {3,7,9,2,6};
        double sum =0;
        double avg;
        for(int i=0 ;i<arr.length;i++){
            sum+=arr[i];
        }
        avg = sum/arr.length;
        System.out.println(avg);
        int j=0;
        while (j < arr.length) {
            if(arr[j] > avg){
                System.out.print(arr[j]+" ");
            }
            j++;
        }
        
        
    }
}
